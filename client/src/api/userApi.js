// src/api/userApi.js
import axiosClient from "./axiosClient";

const userApi = {
  // Admin only
  getAllUsers: () => axiosClient.get("/users"),

  // Admin or same user
  getUserById: (id) => axiosClient.get(`/users/${id}`),

  updateUser: (id, data) => axiosClient.put(`/users/${id}`, data),

  deleteUser: (id) => axiosClient.delete(`/users/${id}`),

  // Logged-in user profile endpoints
  getMyProfile: () => axiosClient.get("/profile/me"),

  updateMyProfile: (data) => axiosClient.put("/profile/update", data),
};

export default userApi;
