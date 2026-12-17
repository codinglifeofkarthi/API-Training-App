// src/services/CreditCardService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/creditcards";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllCreditCards = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createCreditCard = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateCreditCard = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteCreditCard = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
