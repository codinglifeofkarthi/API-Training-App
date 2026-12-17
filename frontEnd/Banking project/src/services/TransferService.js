import axios from "axios";

const BASE_URL = "http://localhost:8080/api/transfers";

const getAuthHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`,
  },
});

export const getAllTransfers = () => axios.get(BASE_URL, getAuthHeaders());

export const getTransferById = (id) =>
  axios.get(`${BASE_URL}/${id}`, getAuthHeaders());

export const createTransfer = (data) =>
  axios.post(BASE_URL, data, getAuthHeaders());

export const updateTransfer = (id, data) =>
  axios.put(`${BASE_URL}/${id}`, data, getAuthHeaders());

export const deleteTransfer = (id) =>
  axios.delete(`${BASE_URL}/${id}`, getAuthHeaders());
