const express = require('express');
const http = require('http');
const { Server } = require('socket.io');
const axios = require('axios');
const path = require('path');

const PORT = 8080; // must match client ENDPOINT
const API_BASE = 'http://localhost:8081/api'; // Spring Boot API (context path /api)

const app = express();
const server = http.createServer(app);
const io = new Server(server, {
  cors: {
    origin: '*',
  }
});

// Serve static React build
const buildPath = path.join(__dirname, '..', 'kwiz-react-src', 'client_old', 'build');
app.use(express.static(buildPath));
app.get('*', (req, res) => {
  res.sendFile(path.join(buildPath, 'index.html'));
});

// Simple in-memory store for connected clients
let clients = {};

io.on('connection', async (socket) => {
  console.log('Socket connected', socket.id);
  clients[socket.id] = { id: socket.id };

  // Fetch quiz questions from Spring API and emit
  try {
    const resp = await axios.get(`${API_BASE}/questions`);
    const quiz = resp.data || [];
    socket.emit('quiz', { quiz });
    // Broadcast client list
    io.emit('clients_names', Object.keys(clients));
  } catch (e) {
    console.error('Failed to fetch questions from API:', e.message);
  }

  socket.on('nouveau_client', (payload) => {
    // simple broadcast
    io.emit('nouveau_client', payload);
  });

  socket.on('clients_answers', (payload) => {
    // forward to all clients for now
    io.emit('clients_answers', payload);
  });

  socket.on('get_scores', async () => {
    // Optionally fetch leaderboard from API
    try {
      const resp = await axios.get(`${API_BASE}/game/leaderboard`);
      socket.emit('clients_scores', resp.data);
    } catch (e) {
      console.error('Failed to fetch leaderboard:', e.message);
    }
  });

  socket.on('disconnect', () => {
    console.log('Socket disconnected', socket.id);
    delete clients[socket.id];
    io.emit('clients_names', Object.keys(clients));
  });
});

