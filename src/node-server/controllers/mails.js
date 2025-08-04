// Full mail controller matching in-memory behavior using MongoDB (Mongoose)

const Mail = require('../models/mails');
const User = require('../models/users');
const Draft = require('../models/draft');
const { isBlacklisted, add, remove } = require('../models/blacklist');
const fs = require('fs');
const path = require('path');

const extractUrls = (text) => {
  const regex = /((?:(https?|ftp):\/\/)?(www\.)?[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)+(:\d+)?(\/[^\s]*)?)/gi;
  return text.match(regex) || [];
};

exports.getAllMails = async (req, res) => {
  const userId = req.user.id;
  const user = await User.findById(userId);
  if (!user) return res.status(404).json({ error: 'User not found' });

  let { folder, isSpam, isFavorite, sender, date, labelId } = req.query;
  if (folder === 'spam') {
    isSpam = 'true';
    folder = undefined;
  }

  const filters = {
    folder,
    sender,
    date,
    labelId,
    isSpam: isSpam === 'true' ? true : isSpam === 'false' ? false : undefined,
    isFavorite: isFavorite === 'true' ? true : isFavorite === 'false' ? false : undefined
  };

  const query = {
    $or: [{ sender: userId }, { receiver: userId }],
    ...(filters.folder && { folder: filters.folder }),
    ...(filters.isSpam !== undefined && { isSpam: filters.isSpam }),
    ...(filters.isFavorite !== undefined && { isFavorite: filters.isFavorite }),
    ...(filters.labelId && { labels: filters.labelId })
  };

  const mails = await Mail.find(query).sort({ time: -1 });
res.status(200).json(mails.map(m => m.toJSON()));
};

exports.sendMail = async (req, res) => {
  const { title, content, receiver, draftId } = req.body;
  const sender = req.user.id;
  const files = req.files || [];

  if (!title || !content || !receiver) {
    return res.status(400).json({ error: 'Missing required fields' });
  }

  const senderUser = await User.findById(sender);
  const receiverUser = await User.findOne({ username: receiver });
  if (!senderUser || !receiverUser) {
    return res.status(404).json({ error: 'Sender or receiver not found' });
  }

  const attachments = files.map(file => {
    const uniqueName = `${Date.now()}-${Math.random().toString(36).substring(2)}-${file.originalname}`;
    const uploadPath = path.join(__dirname, '..', 'uploads', uniqueName);
    fs.writeFileSync(uploadPath, file.buffer);
    return {
      originalname: file.originalname,
      mimetype: file.mimetype,
      size: file.size,
      storedFilename: uniqueName
    };
  });

  const urlsToCheck = [...extractUrls(title), ...extractUrls(content)];
  let isSpam = false;
  for (const url of urlsToCheck) {
    if (await isBlacklisted(url)) {
      isSpam = true;
      break;
    }
  }

  const base = {
    title,
    content,
    attachments,
    isSpam,
    isFavorite: false,
    isRead: false,
    labels: [],
    time: Date.now()
  };

  const sent = new Mail({ ...base, sender, receiver: receiverUser._id, folder: 'sent' });
  const inbox = new Mail({ ...base, sender, receiver: receiverUser._id, folder: 'inbox' });

  await sent.save();
  await inbox.save();

  if (draftId) await Draft.deleteOne({ _id: draftId, sender });

  res.status(201).location(`/api/mails/${sent.id}`).json(sent);
};

exports.getMailById = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });
  if (mail.sender.toString() !== req.user.id && mail.receiver.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Unauthorized' });
  }
res.status(200).json(mail.toJSON());
};

exports.getEnhancedMailById = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });
  if (mail.sender.toString() !== req.user.id && mail.receiver.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Unauthorized' });
  }

  const senderUser = await User.findById(mail.sender);
  const receiverUser = await User.findById(mail.receiver);

  const enriched = {
  ...mail.toJSON(), // ✅ זה מפעיל את ההמרה שהגדרת ב־mailSchema
  senderEmail: senderUser?.username || null,
  receiverEmail: receiverUser?.username || null,
  senderName: senderUser?.name || null,
  receiverName: receiverUser?.name || null
};

  res.status(200).json(enriched);
};

exports.updateMail = async (req, res) => {
  const { title, content } = req.body;
  const mail = await Mail.findById(req.params.id);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });
  if (mail.sender.toString() !== req.user.id && mail.receiver.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Unauthorized' });
  }

  const urls = [...extractUrls(title), ...extractUrls(content)];
  for (const url of urls) {
    if (await isBlacklisted(url)) return res.status(400).json({ error: 'Mail update failed or blacklisted URL' });
  }

  if (title) mail.title = title;
  if (content) mail.content = content;
  await mail.save();

  res.status(204).send();
};

exports.deleteMail = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });
  if (mail.sender.toString() !== req.user.id && mail.receiver.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Unauthorized' });
  }

  await Mail.deleteOne({ _id: req.params.id });
  res.status(204).send();
};

exports.updateIsReadStatus = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });
  if (mail.sender.toString() !== req.user.id && mail.receiver.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Unauthorized' });
  }

  mail.isRead = req.body.isRead;
  await mail.save();
res.status(200).json(mail.toJSON());
};

exports.markAsSpam = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail || mail.receiver.toString() !== req.user.id) {
    return res.status(404).json({ error: 'Mail not found or unauthorized.' });
  }

  mail.isSpam = true;
  const urls = [...extractUrls(mail.title), ...extractUrls(mail.content)];
  for (const url of urls) await add(url);
  await mail.save();

  res.status(200).json({ message: 'Mail marked as spam and URLs blacklisted.' });
};

exports.unmarkAsSpam = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail || mail.receiver.toString() !== req.user.id) {
    return res.status(404).json({ error: 'Mail not found or unauthorized.' });
  }

  mail.isSpam = false;
  const urls = [...extractUrls(mail.title), ...extractUrls(mail.content)];
  for (const url of urls) await remove(url);
  await mail.save();

  res.status(200).json({ message: 'Mail unmarked as spam and URLs removed from blacklist.' });
};

exports.markAsFavorite = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail || (mail.receiver.toString() !== req.user.id && mail.sender.toString() !== req.user.id)) {
    return res.status(404).json({ error: 'Mail not found or unauthorized.' });
  }

  mail.isFavorite = true;
  await mail.save();
  res.status(200).json({ message: 'Mail marked as favorite.' });
};

exports.unmarkAsFavorite = async (req, res) => {
  const mail = await Mail.findById(req.params.id);
  if (!mail || (mail.receiver.toString() !== req.user.id && mail.sender.toString() !== req.user.id)) {
    return res.status(404).json({ error: 'Mail not found or unauthorized.' });
  }

  mail.isFavorite = false;
  await mail.save();
  res.status(200).json({ message: 'Mail unmarked as favorite.' });
};

exports.searchMails = async (req, res) => {
  const userId = req.user.id;
  const query = req.params.query.toLowerCase();

  const mails = await Mail.find({
    $or: [
      { sender: userId },
      { receiver: userId }
    ]
  });

  const results = mails.filter(mail =>
    mail.title.toLowerCase().includes(query) ||
    mail.content.toLowerCase().includes(query)
  );

  res.status(200).json(results);
};

exports.getAdvancedMails = async (req, res) => {
  const userId = req.user.id;
  const user = await User.findById(userId);
  if (!user) return res.status(404).json({ error: 'User not found' });

  const {
    folder, isSpam, isFavorite,
    sender, receiver, subject,
    includes, excludes,
    dateRange
  } = req.query;

  let startDate, endDate;
  if (dateRange) [startDate, endDate] = dateRange.split(',').map(d => new Date(d));

  const query = {
    $or: [{ sender: userId }, { receiver: userId }],
    ...(folder && { folder }),
    ...(isSpam !== undefined && { isSpam: isSpam === 'true' }),
    ...(isFavorite !== undefined && { isFavorite: isFavorite === 'true' })
  };

  let mails = await Mail.find(query);

  if (sender) mails = mails.filter(m => m.sender.toString() === sender);
  if (receiver) mails = mails.filter(m => m.receiver.toString() === receiver);
  if (subject) mails = mails.filter(m => m.title === subject);
  if (includes) mails = mails.filter(m => m.content.includes(includes));
  if (excludes) mails = mails.filter(m => !m.content.includes(excludes));
  if (startDate && endDate) {
    mails = mails.filter(m => new Date(m.time) >= startDate && new Date(m.time) <= endDate);
  }

res.status(200).json(mails.map(m => m.toJSON()));
};

exports.getMailsForLabel = async (req, res) => {
  const userId = req.user.id;
  const labelId = req.params.labelId;

  if (!labelId) return res.status(400).json({ error: 'Invalid labelId' });

  const mails = await Mail.find({
    $or: [{ sender: userId }, { receiver: userId }],
    labels: labelId
  });

res.status(200).json(mails.map(m => m.toJSON()));
};
