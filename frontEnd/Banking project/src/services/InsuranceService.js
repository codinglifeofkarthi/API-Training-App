// src/services/InsuranceService.js

import axios from "axios";

const BASE_URL = "http://localhost:8080/api/insurances";
const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAllInsurance = () => {
  return axios.get(BASE_URL, authHeaders);
};

export const createInsurance = (data) => {
  return axios.post(BASE_URL, data, authHeaders);
};

export const updateInsurance = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders);
};

export const deleteInsurance = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders);
};
