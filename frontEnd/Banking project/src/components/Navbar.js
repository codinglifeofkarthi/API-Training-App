import React from "react";
import { Link, useNavigate } from "react-router-dom";

const Navbar = () => {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  return (
    <nav style={styles.navbar}>
      <ul style={styles.navList}>
        <li><Link to="/dashboard">Dashboard</Link></li>
        <li><Link to="/accounts">Accounts</Link></li>
        <li><Link to="/transfers">Transfers</Link></li>
        <li><Link to="/loans">Loans</Link></li>
        <li><Link to="/credit-cards">Credit Cards</Link></li>
        <li><Link to="/credit-card-transactions">Credit Card Txns</Link></li>
        <li><Link to="/credit-card-payments">Credit Card Payments</Link></li>
        <li><Link to="/debit-cards">Debit Cards</Link></li>
        <li><Link to="/debit-card-transactions">Debit Card Txns</Link></li>
        <li><Link to="/fixed-deposits">Fixed Deposits</Link></li>
        <li><Link to="/insurance">Insurance</Link></li>
        <li>
          <button onClick={handleLogout} style={styles.logoutBtn}>Logout</button>
        </li>
      </ul>
    </nav>
  );
};

const styles = {
  navbar: {
    backgroundColor: "#333",
    padding: "10px",
  },
  navList: {
    listStyle: "none",
    display: "flex",
    flexWrap: "wrap",
    gap: "10px",
    margin: 0,
    padding: 0,
  },
  logoutBtn: {
    backgroundColor: "red",
    color: "white",
    border: "none",
    padding: "5px 10px",
    cursor: "pointer",
  },
};

export default Navbar;
