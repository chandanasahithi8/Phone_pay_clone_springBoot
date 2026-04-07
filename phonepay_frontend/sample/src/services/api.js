import axios from "axios";

const BASE_URL = "http://localhost:8080";

// USER APIs
export const registerUser = (data) =>
  axios.post(`${BASE_URL}/user/register`, data);

export const loginUser = (data) =>
  axios.post(`${BASE_URL}/user/login`, data);


// WALLET APIs
export const getBalanceAPI = (upiId) =>
  axios.get(`${BASE_URL}/wallet/balance/${upiId}`);

export const addMoneyAPI = (data) =>
  axios.post(`${BASE_URL}/wallet/addMoney`, data);

export const sendMoneyAPI = (data, receiverUpi) =>
  axios.post(`${BASE_URL}/wallet/sendMoney?receiverUpi=${receiverUpi}`, data);


// TRANSACTION APIs
export const getTransactionsAPI = (upiId) =>
  axios.get(`${BASE_URL}/transaction/${upiId}`);