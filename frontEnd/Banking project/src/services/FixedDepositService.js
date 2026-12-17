// src/services/FixedDepositService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/deposits";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllFixedDeposits = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createFixedDeposit = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateFixedDeposit = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteFixedDeposit = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
