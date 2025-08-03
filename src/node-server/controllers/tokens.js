const jwt = require('jsonwebtoken');
const bcrypt = require('bcrypt');
const User = require('../models/users');
const Token = require('../models/tokens');
require('dotenv').config();

const SECRET_KEY = process.env.JWT_SECRET;

exports.login = async (req, res) => {
  const { username, password } = req.body;

  if (!username || !password) {
    return res.status(400).json({ error: 'Username and password are required' });
  }

  try {
    const user = await User.findOne({ username });
    if (!user) {
      return res.status(401).json({ error: 'Invalid username or password' });
    }

    const isMatch = await bcrypt.compare(password, user.password);
    if (!isMatch) {
      return res.status(401).json({ error: 'Invalid username or password' });
    }

    const token = jwt.sign(
      { id: user._id.toString(), username: user.username },
      SECRET_KEY,
      { expiresIn: '1h' }
    );

    // לא שומרים במסד בזמן login — רק מחזירים ללקוח
    res.status(200).json({ token });
  } catch (err) {
    res.status(500).json({ error: 'Internal server error' });
  }
};

exports.logout = async (req, res) => {
  const token = req.headers['authorization']?.split(' ')[1];
  if (token) {
    try {
      const payload = jwt.verify(token, SECRET_KEY);
      await Token.create({ token, userId: payload.id }); // סימון הטוקן כמבוטל
    } catch (err) {
      // טוקן לא תקין? מתעלמים
    }
  }
  res.status(200).json({ message: 'Logout successful' });
};
