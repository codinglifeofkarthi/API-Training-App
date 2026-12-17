// src/services/DebitCardTransactionService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/debitcardtransactions";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllDebitCardTransactions = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createDebitCardTransaction = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateDebitCardTransaction = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteDebitCardTransaction = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
