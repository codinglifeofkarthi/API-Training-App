// src/services/CreditCardTransactionService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/creditcardtransactions";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllCreditCardTransactions = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createCreditCardTransaction = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateCreditCardTransaction = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteCreditCardTransaction = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
