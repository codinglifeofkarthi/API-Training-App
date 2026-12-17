import React, { useEffect, useState } from "react";
import { Container, Row, Col, Card, Spinner } from "react-bootstrap";
import {
  getAllAccounts
} from "../services/AccountService";
import {
  getAllTransfers
} from "../services/TransferService";
import {
  getAllLoans
} from "../services/LoanService";
import {
  getAllCreditCards
} from "../services/CreditCardService";
import {
  getAllDebitCards
} from "../services/DebitCardService";
import {
  getAllFixedDeposits
} from "../services/FixedDepositService";
import {
  getAllInsurance
} from "../services/InsuranceService";
import {
  getAllCreditCardTransactions
} from "../services/CreditCardTransactionService";
import {
  getAllCreditCardPayments
} from "../services/CreditCardPaymentService";

const Dashboard = () => {
  const [data, setData] = useState({
    accounts: [],
    transfers: [],
    loans: [],
    creditCards: [],
    debitCards: [],
    fixedDeposits: [],
    insurances: [],
    creditCardTransactions: [],
    creditCardPayments: [],
  });

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    Promise.all([
      getAllAccounts(),
      getAllTransfers(),
      getAllLoans(),
      getAllCreditCards(),
      getAllDebitCards(),
      getAllFixedDeposits(),
      getAllInsurance(),
      getAllCreditCardTransactions(),
      getAllCreditCardPayments()
    ])
      .then(([acc, trans, loans, cc, dc, fd, ins, ccTxns, ccPays]) => {
        setData({
          accounts: acc.data,
          transfers: trans.data,
          loans: loans.data,
          creditCards: cc.data,
          debitCards: dc.data,
          fixedDeposits: fd.data,
          insurances: ins.data,
          creditCardTransactions: ccTxns.data,
          creditCardPayments: ccPays.data,
        });
        setLoading(false);
      })
      .catch((err) => {
        console.error("Dashboard loading error", err);
        setLoading(false);
      });
  }, []);

  const renderCard = (title, count, bg) => (
    <Col md={4} className="mb-4">
      <Card bg={bg} text="white" className="shadow-sm">
        <Card.Body>
          <Card.Title className="text-center">{title}</Card.Title>
          <Card.Text className="text-center display-6">{count}</Card.Text>
        </Card.Body>
      </Card>
    </Col>
  );

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" variant="primary" />
        <p className="mt-2">Loading Dashboard...</p>
      </Container>
    );
  }

  return (
    <Container className="mt-4">
      <h2 className="text-center mb-4 text-primary">SCB Bank Dashboard</h2>
      <Row>
        {renderCard("Accounts", data.accounts.length, "primary")}
        {renderCard("Transfers", data.transfers.length, "success")}
        {renderCard("Loans", data.loans.length, "info")}
        {renderCard("Credit Cards", data.creditCards.length, "warning")}
        {renderCard("Credit Card Txns", data.creditCardTransactions.length, "dark")}
        {renderCard("Credit Card Payments", data.creditCardPayments.length, "secondary")}
        {renderCard("Debit Cards", data.debitCards.length, "danger")}
        {renderCard("Fixed Deposits", data.fixedDeposits.length, "primary")}
        {renderCard("Insurances", data.insurances.length, "success")}
      </Row>
    </Container>
  );
};

export default Dashboard;
