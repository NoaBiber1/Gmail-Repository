const mongoose = require('mongoose');

const mailSchema = new mongoose.Schema({
  sender: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  receiver: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  title: { type: String, required: true },
  content: { type: String, required: true },
  attachments: [{
    originalname: String,
    mimetype: String,
    storedFilename: String,
    size: Number
  }],
  folder: { type: String, required: true }, // 'sent' / 'inbox'
  isFavorite: { type: Boolean, default: false },
  isSpam: { type: Boolean, default: false },
  isRead: { type: Boolean, default: false },
  labels: [{ type: mongoose.Schema.Types.ObjectId, ref: 'Label' }],
  time: { type: Date, default: Date.now }
});

// המרה ל-id והסרת __v
mailSchema.set('toJSON', {
  virtuals: true,
  versionKey: false,
  transform: (_, ret) => {
    ret.id = ret._id;
    delete ret._id;
  }
});

module.exports = mongoose.model('Mail', mailSchema);
