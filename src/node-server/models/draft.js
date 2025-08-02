const mongoose = require('mongoose');

const draftSchema = new mongoose.Schema({
  title: { type: String, default: '' },
  content: { type: String, default: '' },
  receiver: { type: String, default: '' },
  sender: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  time: { type: Date, default: Date.now }
});

// שמירה על id במקום _id, מחיקת __v
draftSchema.set('toJSON', {
  virtuals: true,
  versionKey: false,
  transform: (_, ret) => {
    ret.id = ret._id;
    delete ret._id;
  }
});

module.exports = mongoose.model('Draft', draftSchema);
