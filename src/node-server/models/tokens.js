const mongoose = require('mongoose');

const tokenSchema = new mongoose.Schema({
  token: { type: String, required: true },
  userId: { type: mongoose.Schema.Types.ObjectId, ref: 'User', required: true },
  createdAt: { type: Date, default: Date.now, expires: '7d' }
});

tokenSchema.statics.isTokenBlacklisted = async function (token) {
  const found = await this.findOne({ token });
  return !!found;
};

module.exports = mongoose.model('Token', tokenSchema);
