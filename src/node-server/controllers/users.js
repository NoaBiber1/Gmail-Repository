const User = require('../models/users');
const bcrypt = require('bcrypt');

exports.registerUser = async (req, res, next) => {
  try {
    let avatarUrl;
    if (req.file) {
      avatarUrl = `http://localhost:9090/uploads/avatars/${req.file.filename}`;
    } else if (req.body.avatar) {
      avatarUrl = req.body.avatar;
    }

    const { name, surname, gender, day, month, year, username, password, confirmPassword } = req.body;
    const pwdRegex = /^(?=.*[A-Za-z])(?=.*\d)(?=.*[\x21-\x2F\x3A-\x40\x5B-\x60\x7B-\x7E])[\x21-\x7E]{8,20}$/;

    if (!name) return res.status(400).json({ error: 'Enter first name' });
    if (!day || !month || !year) return res.status(400).json({ error: 'Please fill in a complete date of birth' });
    if (!username) return res.status(400).json({ error: 'Enter a MeMail address' });
    if (!/^[A-Za-z0-9.]+@[A-Za-z0-9]+\.[A-Za-z]{2,}$/.test(username)) {
      return res.status(400).json({
        error: 'Sorry, only letters (a-z), numbers (0-9), and periods (.) are allowed.'
      });
    }
    const existingUser = await User.findOne({ username });
    if (existingUser) return res.status(400).json({ error: 'That username is taken. Try another.' });

    if (!password || !confirmPassword) return res.status(400).json({ error: 'Enter a password' });
    if (!pwdRegex.test(password)) {
      return res.status(400).json({
        error: 'Your password must be 8-20 characters long, contain letters and numbers, and must not contain spaces, special characters, or emoji.'
      });
    }
    if (password !== confirmPassword) return res.status(400).json({ error: "Those passwords didn't match. Try again." });
    if (!avatarUrl) return res.status(400).json({ error: 'Please select an avatar' });

    const hashedPassword = await bcrypt.hash(password, 10);
    const fullName = surname !== "" ? name + " " + surname : name;

    const newUser = new User({
      name: fullName,
      gender,
      birthday: { day, month, year },
      username,
      password: hashedPassword,
      avatarUrl
    });

    await newUser.save();

    const { _id: id } = newUser;
    const birthday = { day, month, year };
    res.status(201).json({ id, fullName, gender, birthday, username, avatarUrl });
  } catch (err) {
    next(err);
  }
};

exports.getUserById = async (req, res) => {
  const id = req.params.id;
  if (req.user && req.user.id !== id) {
    return res.status(403).json({ error: 'Forbidden' });
  }

  const user = await User.findById(id).select('-password');
  if (!user) return res.status(404).json({ error: 'User not found' });

  res.status(200).json(user);
};

exports.validate = async (req, res) => {
  const { step, username } = req.body;
  if (step === 2) {
    const user = await User.findOne({ username });
    if (user) return res.status(400).json({ error: 'That username is taken. Try another.' });
  }
  res.status(200).json({ ok: true });
};

exports.uploadAvatar = (req, res) => {
  if (!req.file) {
    return res.status(400).json({ error: 'No file received' });
  }
  const avatarPath = `http://localhost:9090/uploads/avatars/${req.file.filename}`;
  res.json({ avatarUrl: avatarPath });
};
