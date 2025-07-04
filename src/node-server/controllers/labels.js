const Mail = require('../models/mails');
const User = require('../models/users');
const Label = require('../models/labels'); // ודא שהשם תואם למודל שלך

function authorizeOwnership(resource, userId, res) {
  if (resource.userId.toString() !== userId) {
    res.status(403).json({ error: 'Unauthorized' });
    return false;
  }
  return true;
}

exports.createLabel = async (req, res) => {
  const userId = req.user.id;
  const { name } = req.body;

  if (!name) return res.status(400).json({ error: 'Name is required' });

  const user = await User.findById(userId);
  if (!user) return res.status(404).json({ error: 'User not found' });

  const existingLabels = await Label.find({ userId });
  const labelExists = existingLabels.some(label => label.name === name);

  if (labelExists) {
    return res.status(409).json({ error: 'Label with the same name already exists for this user' });
  }

  const label = new Label({ name, userId });
  await label.save();
  res.status(201).location(`/api/labels/${label.id}`).json(label); // ✔️ id במקום _id
};

exports.getAllLabels = async (req, res) => {
  const userId = req.user.id;
  const user = await User.findById(userId);
  if (!user) return res.status(404).json({ error: 'User not found' });

  const labels = await Label.find({ userId });
  res.status(200).json(labels); // ✔️ toJSON במודל מטפל ב-id
};

exports.getLabelById = async (req, res) => {
  const id = req.params.id;
  const label = await Label.findById(id);
  if (!label) return res.status(404).json({ error: 'Label not found' });
  if (!authorizeOwnership(label, req.user.id, res)) return;
  res.status(200).json(label);
};

exports.updateLabel = async (req, res) => {
  const id = req.params.id;
  const { name } = req.body;
  const label = await Label.findById(id);
  if (!label) return res.status(404).json({ error: 'Label not found' });
  if (!authorizeOwnership(label, req.user.id, res)) return;

  label.name = name;
  await label.save();
  res.status(204).send();
};

exports.deleteLabel = async (req, res) => {
  const id = req.params.id;
  const label = await Label.findById(id);
  if (!label) return res.status(404).json({ error: 'Label not found' });
  if (!authorizeOwnership(label, req.user.id, res)) return;

  await Label.deleteOne({ _id: id });
  res.status(204).send();
};

exports.removeLabelFromMail = async (req, res) => {
  const mailId = req.params.id;
  const labelId = req.params.labelId;

  const mail = await Mail.findById(mailId);
  if (!mail) return res.status(404).json({ error: 'Mail not found' });

  if (mail.receiver !== req.user.id && mail.sender.toString() !== req.user.id) {
    return res.status(403).json({ error: 'Not authorized' });
  }

  mail.labels = mail.labels.filter(id => id.toString() !== labelId);
  await mail.save();

  res.status(200).json(mail); // ✔️ מחזיר את mail בדיוק כפי שהיה
};

exports.addLabelToMail = async (req, res) => {
  try {
    const mailId = req.params.id;
    const { labelId } = req.body;

    if (!labelId) {
      return res.status(400).json({ error: 'labelId is required' });
    }

    const mail = await Mail.findById(mailId);
    if (!mail) {
      return res.status(404).json({ error: 'Mail not found' });
    }

    if (mail.receiver !== req.user.id && mail.sender.toString() !== req.user.id) {
      return res.status(403).json({ error: 'Not authorized to label this mail' });
    }

    const label = await Label.findById(labelId);
    if (!label) {
      return res.status(404).json({ error: 'Label not found' });
    }

    if (!mail.labels.includes(labelId)) {
      mail.labels.push(labelId);
    }
    await mail.save();

    return res.status(200).json(mail);
  } catch (error) {
    console.error('Error in addLabelToMail:', error);
    return res.status(500).json({ error: 'Internal server error' });
  }
};
