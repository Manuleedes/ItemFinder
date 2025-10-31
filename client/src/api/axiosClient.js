// src/api/axiosClient.js
import axios from "axios";

const BASE_URL = "http://localhost:8080/api/v1"; // adjust if different

const axiosClient = axios.create({
  baseURL: BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

// Add JWT token automatically to every request
axiosClient.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Handle errors globally
axiosClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      console.error("Unauthorized — redirecting to login");
      // optionally redirect
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export default axiosClient;
