import React from "react";
import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";

import Login from "./components/Login";
import Dashboard from "./components/Dashboard";
import Account from "./components/Account";
import Transfer from "./components/Transfer";
import Loan from "./components/Loan";
import CreditCard from "./components/CreditCard";
import CreditCardTransaction from "./components/CreditCardTransaction";
import CreditCardPayment from "./components/CreditCardPayment";
import DebitCard from "./components/DebitCard";
import DebitCardTransaction from "./components/DebitCardTransaction";
import FixedDeposit from "./components/FixedDeposit";
import DashboardScreen from "./components/DashboardScreen";
import Insurance from "./components/Insurance";
import Navbar from "./components/Navbar";
import './styles/scb-theme.css';
import 'bootstrap/dist/css/bootstrap.min.css';



const ProtectedRoute = ({ children }) => {
  const token = localStorage.getItem("token");
  return token ? (
    <>
      <Navbar />
      {children}
    </>
  ) : (
    <Navigate to="/" />
  );
};

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
        <Route path="/accounts" element={<ProtectedRoute><Account /></ProtectedRoute>} />
        <Route path="/transfers" element={<ProtectedRoute><Transfer /></ProtectedRoute>} />
        <Route path="/loans" element={<ProtectedRoute><Loan /></ProtectedRoute>} />
        <Route path="/credit-cards" element={<ProtectedRoute><CreditCard /></ProtectedRoute>} />
        <Route path="/credit-card-transactions" element={<ProtectedRoute><CreditCardTransaction /></ProtectedRoute>} />
        <Route path="/credit-card-payments" element={<ProtectedRoute><CreditCardPayment /></ProtectedRoute>} />
        <Route path="/debit-cards" element={<ProtectedRoute><DebitCard /></ProtectedRoute>} />
        <Route path="/debit-card-transactions" element={<ProtectedRoute><DebitCardTransaction /></ProtectedRoute>} />
        <Route path="/fixed-deposits" element={<ProtectedRoute><FixedDeposit /></ProtectedRoute>} />
        <Route path="/insurance" element={<ProtectedRoute><Insurance /></ProtectedRoute>} />
      </Routes>
    </Router>
  );
}

export default App;
