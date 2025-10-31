// src/api/itemApi.js
import axiosClient from "./axiosClient";

const itemApi = {
  // Lost Items
  createLostItem: (data) => axiosClient.post("/lost-items", data),
  getMyLostItems: () => axiosClient.get("/lost-items/myItems"),
  getAllLostItems: () => axiosClient.get("/lost-items"),
  updateLostItem: (id, data) => axiosClient.put(`/lost-items/${id}`, data),
  deleteLostItem: (id) => axiosClient.delete(`/lost-items/${id}`),
  approveLostItem: (id) => axiosClient.put(`/lost-items/approve/${id}`),

  // Found Reports
  createFoundReport: (lostItemId, data) =>
    axiosClient.post(`/found-reports/${lostItemId}`, data),
  getMyReports: () => axiosClient.get("/found-reports/my"),
  getReportsForLostItem: (lostItemId) =>
    axiosClient.get(`/found-reports/lost-item/${lostItemId}`),
  verifyReport: (reportId) => axiosClient.put(`/found-reports/verify/${reportId}`),
  markResolved: (reportId) =>
    axiosClient.put(`/found-reports/resolve/${reportId}`),
};

export default itemApi;
