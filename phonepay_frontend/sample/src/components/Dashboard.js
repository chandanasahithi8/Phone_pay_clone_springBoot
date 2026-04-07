import React, { useState } from "react";
import "./Dashboard.css";
import {
  addMoneyAPI,
  sendMoneyAPI,
  getBalanceAPI,
  getTransactionsAPI
} from "../services/api";

function Dashboard() {

  const [balance, setBalance] = useState(0);
  const [myUpi, setMyUpi] = useState("");

  const [receiverUpi, setReceiverUpi] = useState("");
  const [amount, setAmount] = useState("");

  const [transactions, setTransactions] = useState([]);

  // CHECK BALANCE
  const checkBalance = async () => {
    try {
      const res = await getBalanceAPI(myUpi);
      setBalance(res.data);
    } catch (err) {
      alert("Error fetching balance");
    }
  };

  // ADD MONEY
  const addMoney = async () => {
    try {

      const data = {
        upiId: myUpi,
        balance: 100
      };

      await addMoneyAPI(data);

      alert("₹100 Added Successfully");

      checkBalance();
      loadTransactions();

    } catch (err) {
      alert("Add money failed");
    }
  };

  // SEND MONEY
  const sendMoney = async (e) => {

    e.preventDefault();

    try {

      const data = {
        upiId: myUpi,
        balance: amount
      };

      const res = await sendMoneyAPI(data, receiverUpi);

      alert(res.data);

      checkBalance();
      loadTransactions();

    } catch (err) {
      alert("Transaction Failed");
    }
  };

  // LOAD TRANSACTIONS
  const loadTransactions = async () => {

    try {

      const res = await getTransactionsAPI(myUpi);

      setTransactions(res.data);

    } catch (err) {
      console.log(err);
    }
  };

  return (

    <div className="dashboard">

      <h2>PhonePay Wallet</h2>

      {/* USER UPI */}
      <input
        placeholder="Enter Your UPI ID"
        value={myUpi}
        onChange={(e) => setMyUpi(e.target.value)}
      />

      <button onClick={checkBalance}>Check Balance</button>

      {/* WALLET CARD */}
      <div className="wallet-card">

        <h1>₹ {balance}</h1>

        <button onClick={addMoney}>
          Add ₹100
        </button>

      </div>

      {/* SEND MONEY */}
      <div className="send-money">

        <h3>Send Money</h3>

        <form onSubmit={sendMoney}>

          <label>Recipient UPI ID</label>

          <input
            type="text"
            placeholder="Enter UPI ID"
            value={receiverUpi}
            onChange={(e) => setReceiverUpi(e.target.value)}
          />

          <label>Amount (₹)</label>

          <input
            type="number"
            placeholder="Enter amount"
            value={amount}
            onChange={(e) => setAmount(e.target.value)}
          />

          <button className="send-btn">
            Send Money
          </button>

        </form>

      </div>

      {/* TRANSACTION HISTORY */}

      <div className="transactions">

        <h3>Transaction History</h3>

        <button onClick={loadTransactions}>
          Load Transactions
        </button>

        {transactions.length === 0 && (
          <p>No transactions found</p>
        )}

        {transactions.map((t) => (

          <div key={t.id} className="txn">

            <p>
              {t.senderUpi} → {t.receiverUpi}
            </p>

            <p>₹ {t.amount}</p>

            <p>{t.date}</p>

          </div>

        ))}

      </div>

    </div>

  );
}

export default Dashboard;