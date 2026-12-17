import axios from "axios";

const BASE_URL = "http://localhost:8080/api/loans";

const getAuthHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`,
  },
});

export const getAllLoans = () => axios.get(BASE_URL, getAuthHeaders());

export const getLoanById = (id) =>
  axios.get(`${BASE_URL}/${id}`, getAuthHeaders());

export const createLoan = (data) =>
  axios.post(BASE_URL, data, getAuthHeaders());

export const updateLoan = (id, data) =>
  axios.put(`${BASE_URL}/${id}`, data, getAuthHeaders());

export const deleteLoan = (id) =>
  axios.delete(`${BASE_URL}/${id}`, getAuthHeaders());
