const mongoose = require('mongoose');

const userSchema = new mongoose.Schema({
  name: { type: String, required: true },

  gender: {
    type: String,
    enum: ['male', 'female', 'rather not say'],
    required: true,
    set: val => val.toLowerCase()
  },

  birthday: {
    day: { type: Number, required: true },
    month: { type: Number, required: true },
    year: { type: Number, required: true }
  },

  username: { type: String, required: true, unique: true },
  password: { type: String, required: true },
  avatarUrl: { type: String }
});

module.exports = mongoose.model('User', userSchema);
