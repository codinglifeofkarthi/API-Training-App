// src/services/DashboardService.js
import axios from "axios";

const BASE_URL = "http://localhost:8080/api";

const token = localStorage.getItem("token");

const authHeaders = {
  headers: {
    Authorization: `Bearer ${token}`,
  },
};

export const getAccounts = () => axios.get(`${BASE_URL}/accounts`, authHeaders);
export const getTransfers = () => axios.get(`${BASE_URL}/transfers`, authHeaders);
export const getLoans = () => axios.get(`${BASE_URL}/loans`, authHeaders);
export const getCreditCards = () => axios.get(`${BASE_URL}/creditcards`, authHeaders);
export const getCreditCardTransactions = () =>
  axios.get(`${BASE_URL}/creditcardtransactions`, authHeaders);
export const getCreditCardPayments = () =>
  axios.get(`${BASE_URL}/creditcardpayments`, authHeaders);
export const getDebitCards = () => axios.get(`${BASE_URL}/debitcards`, authHeaders);
export const getDebitCardTransactions = () =>
  axios.get(`${BASE_URL}/debitcardtransactions`, authHeaders);
export const getDeposits = () => axios.get(`${BASE_URL}/deposits`, authHeaders);
export const getInsurance = () => axios.get(`${BASE_URL}/insurances`, authHeaders);
