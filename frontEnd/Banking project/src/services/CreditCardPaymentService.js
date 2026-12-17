// src/services/CreditCardPaymentService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/creditcardpayments";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllCreditCardPayments = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createCreditCardPayment = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateCreditCardPayment = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteCreditCardPayment = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
