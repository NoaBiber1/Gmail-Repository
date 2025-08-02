const Draft = require('../models/draft');

exports.createDraft = async (req, res) => {
  const { title = '', content = '', receiver = '' } = req.body;
  const sender = req.user.id;
  try {
    const draft = new Draft({ title, content, receiver, sender });
    await draft.save();
    res.status(201).json(draft);
  } catch (err) {
    res.status(500).json({ error: 'Failed to create draft' });
  }
};

exports.updateDraft = async (req, res) => {
  const { id } = req.params;
  const { title, content, receiver } = req.body;
  const sender = req.user.id;
  try {
    const updated = await Draft.findOneAndUpdate(
      { _id: id, sender },
      { title, content, receiver },
      { new: true }
    );
    if (!updated) return res.status(404).json({ error: 'Draft not found' });
    res.status(200).json(updated);
  } catch (err) {
    res.status(500).json({ error: 'Failed to update draft' });
  }
};

exports.getDraftById = async (req, res) => {
  try {
    const draft = await Draft.findOne({ _id: req.params.id, sender: req.user.id });
    if (!draft) return res.status(404).json({ error: 'Draft not found' });
    res.json(draft);
  } catch (err) {
    res.status(500).json({ error: 'Failed to fetch draft' });
  }
};

exports.deleteDraft = async (req, res) => {
  try {
    const result = await Draft.deleteOne({ _id: req.params.id, sender: req.user.id });
    if (result.deletedCount === 0) return res.status(404).json({ error: 'Draft not found' });
    res.status(204).send();
  } catch (err) {
    res.status(500).json({ error: 'Failed to delete draft' });
  }
};

exports.getAllDrafts = async (req, res) => {
  try {
    const drafts = await Draft.find({ sender: req.user.id });
    res.json(drafts);
  } catch (err) {
    res.status(500).json({ error: 'Failed to fetch drafts' });
  }
};
