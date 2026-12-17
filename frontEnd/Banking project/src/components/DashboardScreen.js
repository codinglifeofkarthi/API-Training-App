// src/components/DashboardScreen.js

import React, { useEffect, useState } from "react";
import axios from "axios";
import { Container, Card, Table, Row, Col } from "react-bootstrap";

const DashboardScreen = ({ accountId }) => {
  const [dashboardData, setDashboardData] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    const token = localStorage.getItem("token");
    if (!token) {
      setError("Unauthorized. Please login again.");
      return;
    }

    axios
      .get(`http://localhost:8080/api/dashboard/${accountId}`, {
        headers: { Authorization: `Bearer ${token}` },
      })
      .then((res) => {
        setDashboardData(res.data);
        setError("");
      })
      .catch((err) => {
        console.error("Error fetching dashboard", err);
        setError("Unable to fetch dashboard data.");
      });
  }, [accountId]);

  if (error) {
    return <div className="text-danger text-center mt-4">{error}</div>;
  }

  if (!dashboardData) {
    return <div className="text-center mt-4">Loading dashboard...</div>;
  }

  const {
    customerInfo,
    balance,
    transactions,
    fixedDeposits,
    insurancePolicies,
  } = dashboardData;

  return (
    <Container className="mt-4">
      <h3 className="text-center text-primary">Account Dashboard</h3>

      {/* Customer Info */}
      <Card className="mb-4 shadow">
        <Card.Body>
          <Card.Title>Customer Info</Card.Title>
          <Row>
            <Col><strong>Name:</strong> {customerInfo.name}</Col>
            <Col><strong>Email:</strong> {customerInfo.email}</Col>
            <Col><strong>Phone:</strong> {customerInfo.phone}</Col>
          </Row>
          <Row>
            <Col><strong>Address:</strong> {customerInfo.address}</Col>
            <Col><strong>Account Type:</strong> {customerInfo.accountType}</Col>
          </Row>
        </Card.Body>
      </Card>

      {/* Account Balance */}
      <Card className="mb-4 shadow">
        <Card.Body>
          <Card.Title>Account Balance</Card.Title>
          <h5>₹ {balance}</h5>
        </Card.Body>
      </Card>

      {/* Transactions */}
      <Card className="mb-4 shadow">
        <Card.Body>
          <Card.Title>Recent Transactions</Card.Title>
          <Table striped bordered hover>
            <thead>
              <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Date</th>
              </tr>
            </thead>
            <tbody>
              {transactions.map((txn) => (
                <tr key={txn.id}>
                  <td>{txn.id}</td>
                  <td>{txn.type}</td>
                  <td>₹ {txn.amount}</td>
                  <td>{txn.date}</td>
                </tr>
              ))}
            </tbody>
          </Table>
        </Card.Body>
      </Card>

      {/* Fixed Deposits */}
      <Card className="mb-4 shadow">
        <Card.Body>
          <Card.Title>Fixed Deposits</Card.Title>
          <Table striped bordered hover>
            <thead>
              <tr>
                <th>ID</th>
                <th>Principal</th>
                <th>Rate (%)</th>
                <th>Term (months)</th>
                <th>Start</th>
                <th>Maturity</th>
              </tr>
            </thead>
            <tbody>
              {fixedDeposits.map((fd) => (
                <tr key={fd.id}>
                  <td>{fd.id}</td>
                  <td>₹ {fd.principal}</td>
                  <td>{fd.interestRate}</td>
                  <td>{fd.term}</td>
                  <td>{fd.startDate}</td>
                  <td>{fd.maturityDate}</td>
                </tr>
              ))}
            </tbody>
          </Table>
        </Card.Body>
      </Card>

      {/* Insurance */}
      <Card className="mb-4 shadow">
        <Card.Body>
          <Card.Title>Insurance Policies</Card.Title>
          <Table striped bordered hover>
            <thead>
              <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Provider</th>
                <th>Sum Insured</th>
                <th>Premium</th>
                <th>Start</th>
                <th>End</th>
              </tr>
            </thead>
            <tbody>
              {insurancePolicies.map((ins) => (
                <tr key={ins.id}>
                  <td>{ins.id}</td>
                  <td>{ins.policyType}</td>
                  <td>{ins.provider}</td>
                  <td>₹ {ins.sumInsured}</td>
                  <td>₹ {ins.premium}</td>
                  <td>{ins.startDate}</td>
                  <td>{ins.endDate}</td>
                </tr>
              ))}
            </tbody>
          </Table>
        </Card.Body>
      </Card>
    </Container>
  );
};

export default DashboardScreen;
