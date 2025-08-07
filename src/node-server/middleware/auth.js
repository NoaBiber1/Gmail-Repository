const jwt = require('jsonwebtoken');
const Token = require('../models/tokens');
require('dotenv').config();

const SECRET_KEY = process.env.JWT_SECRET;

async function authenticateToken(req, res, next) {
  const authHeader = req.headers['authorization'];
  const token = authHeader && authHeader.split(' ')[1];

  if (!token) return res.sendStatus(401);

  try {
    const tokenExists = await Token.findOne({ token });
    if (tokenExists) return res.status(403).json({ error: 'Token is invalidated' });

    const user = jwt.verify(token, SECRET_KEY);
    req.user = user;
    next();
  } catch (err) {
    res.status(403).json({ error: 'Invalid token' });
  }
}

module.exports = authenticateToken;
