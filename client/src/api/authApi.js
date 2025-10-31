// src/api/authApi.js
import axiosClient from "./axiosClient";

const authApi = {
  register: (data) => axiosClient.post("/auth/register", data),

  login: async (data) => {
    const response = await axiosClient.post("/auth/login", data);
    if (response.data?.token) {
      localStorage.setItem("token", response.data.token);
    }
    return response.data;
  },

  logout: () => {
    localStorage.removeItem("token");
  },
};

export default authApi;
