import React, { useState, useEffect } from "react";
import { Container, Row, Col, Card, Form, Button, Table } from "react-bootstrap";
import {
  getAllCreditCardTransactions,
  createCreditCardTransaction,
  updateCreditCardTransaction,
  deleteCreditCardTransaction,
} from "../services/CreditCardTransactionService";

function CreditCardTransaction() {
  const [transactions, setTransactions] = useState([]);
  const [form, setForm] = useState({
    cardNumber: "",
    txnDate: "",
    amount: "",
    merchant: "",
    description: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchTransactions();
  }, []);

  const fetchTransactions = () => {
    getAllCreditCardTransactions()
      .then((res) => setTransactions(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const resetForm = () => {
    setForm({
      cardNumber: "",
      txnDate: "",
      amount: "",
      merchant: "",
      description: "",
    });
    setEditingId(null);
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const request = editingId
      ? updateCreditCardTransaction(editingId, form)
      : createCreditCardTransaction(form);

    request
      .then(() => {
        fetchTransactions();
        resetForm();
      })
      .catch((err) => console.error("Save error", err));
  };

  const handleEdit = (transaction) => {
    setEditingId(transaction.id);
    setForm({
      cardNumber: transaction.cardNumber,
      txnDate: transaction.txnDate,
      amount: transaction.amount,
      merchant: transaction.merchant,
      description: transaction.description,
    });
  };

  const handleDelete = (id) => {
    deleteCreditCardTransaction(id)
      .then(() => fetchTransactions())
      .catch((err) => console.error("Delete error", err));
  };

  return (
    <Container className="mt-4">
      <Card>
        <Card.Header className="bg-primary text-white text-center">
          Credit Card Transaction Management
        </Card.Header>
        <Card.Body>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={2}>
                <Form.Group className="mb-3">
                  <Form.Label>Credit Card ID</Form.Label>
                  <Form.Control
                    type="number"
                    name="cardNumber"
                    value={form.cardNumber}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={2}>
                <Form.Group className="mb-3">
                  <Form.Label>Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="txnDate"
                    value={form.txnDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={2}>
                <Form.Group className="mb-3">
                  <Form.Label>Amount</Form.Label>
                  <Form.Control
                    type="number"
                    name="amount"
                    value={form.amount}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={3}>
                <Form.Group className="mb-3">
                  <Form.Label>Merchant</Form.Label>
                  <Form.Control
                    type="text"
                    name="merchant"
                    value={form.merchant}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={3}>
                <Form.Group className="mb-3">
                  <Form.Label>Description</Form.Label>
                  <Form.Control
                    type="text"
                    name="description"
                    value={form.description}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Button variant="success" type="submit" className="me-2">
              {editingId ? "Update" : "Add"} Transaction
            </Button>
            {editingId && (
              <Button variant="secondary" onClick={resetForm}>
                Cancel
              </Button>
            )}
          </Form>
        </Card.Body>
      </Card>

      <Card className="mt-4">
        <Card.Header className="bg-dark text-white">All Credit Card Transactions</Card.Header>
        <Card.Body>
          <Table striped bordered hover responsive>
            <thead className="table-primary">
              <tr>
                <th>ID</th>
                <th>Credit Card ID</th>
                <th>Date</th>
                <th>Amount</th>
                <th>Merchant</th>
                <th>Description</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {transactions.map((txn) => (
                <tr key={txn.id}>
                  <td>{txn.id}</td>
                  <td>{txn.cardNumber}</td>
                  <td>{txn.txnDate}</td>
                  <td>{txn.amount}</td>
                  <td>{txn.merchant}</td>
                  <td>{txn.description}</td>
                  <td>
                    <Button
                      variant="warning"
                      size="sm"
                      className="me-2"
                      onClick={() => handleEdit(txn)}
                    >
                      Edit
                    </Button>
                    <Button
                      variant="danger"
                      size="sm"
                      onClick={() => handleDelete(txn.id)}
                    >
                      Delete
                    </Button>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        </Card.Body>
      </Card>
    </Container>
  );
}

export default CreditCardTransaction;
