import axios from "axios";

const BASE_URL = "http://localhost:8080/api/accounts";

const authHeaders = () => ({
  headers: {
    Authorization: `Bearer ${localStorage.getItem("token")}`,
  },
});

export const getAllAccounts = () => {
  return axios.get(BASE_URL, authHeaders());
};

export const createAccount = (data) => {
  return axios.post(BASE_URL, data, authHeaders());
};

export const updateAccount = (id, data) => {
  return axios.put(`${BASE_URL}/${id}`, data, authHeaders());
};

export const deleteAccount = (id) => {
  return axios.delete(`${BASE_URL}/${id}`, authHeaders());
};
