import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:9090/api"
});

// ---- USER ----
export const createUser = (username) =>
  API.post("/users", { username });

// ---- FEED ----
export const getFeed = () => API.get("/feed");

// ---- LIKE ----
export const likePost = (userId, postId) =>
  API.post("/like", { userId, postId });

export const likeComment = (userId, commentId) =>
  API.post("/like", { userId, commentId });

// ---- LEADERBOARD ----
export const getLeaderboard = (days = 7) =>
  API.get(`/leaderboard?days=${days}`);
