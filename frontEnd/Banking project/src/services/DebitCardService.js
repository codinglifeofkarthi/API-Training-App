import axios from "axios";

const BASE_URL = "http://localhost:8080/api/debitcards";

const getAuthHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`,
  },
});

export const getAllDebitCards = () => axios.get(BASE_URL, getAuthHeaders());

export const getDebitCardById = (id) =>
  axios.get(`${BASE_URL}/${id}`, getAuthHeaders());

export const createDebitCard = (data) =>
  axios.post(BASE_URL, data, getAuthHeaders());

export const updateDebitCard = (id, data) =>
  axios.put(`${BASE_URL}/${id}`, data, getAuthHeaders());

export const deleteDebitCard = (id) =>
  axios.delete(`${BASE_URL}/${id}`, getAuthHeaders());
