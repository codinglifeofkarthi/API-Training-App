import React, { useState, useEffect } from "react";
import {
  Container,
  Card,
  Form,
  Button,
  Table,
  Row,
  Col,
} from "react-bootstrap";
import {
  getAllDebitCardTransactions,
  createDebitCardTransaction,
  updateDebitCardTransaction,
  deleteDebitCardTransaction,
} from "../services/DebitCardTransactionService";

const DebitCardTransaction = () => {
  const [transactions, setTransactions] = useState([]);
  const [form, setForm] = useState({
    txnDate: "",
    amount: "",
    description: "",
    merchant: "",
    cardNumber: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchTransactions();
  }, []);

  const fetchTransactions = () => {
    getAllDebitCardTransactions()
      .then((res) => setTransactions(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const action = editingId
      ? updateDebitCardTransaction(editingId, form)
      : createDebitCardTransaction(form);
    action
      .then(() => {
        fetchTransactions();
        resetForm();
      })
      .catch((err) => console.error("Submit error", err));
  };

  const handleEdit = (tx) => {
    setForm({
      txnDate: tx.txnDate,
      amount: tx.amount,
      description: tx.description,
      merchant: tx.merchant,
      cardNumber: tx.cardNumber,
    });
    setEditingId(tx.id);
  };

  const handleDelete = (id) => {
    deleteDebitCardTransaction(id)
      .then(fetchTransactions)
      .catch((err) => console.error("Delete error", err));
  };

  const resetForm = () => {
    setForm({
      txnDate: "",
      amount: "",
      description: "",
      merchant: "",
      cardNumber: "",
    });
    setEditingId(null);
  };

  return (
    <Container className="mt-4">
      <Card className="shadow-sm">
        <Card.Body>
          <Card.Title className="text-primary text-center">
            {editingId ? "Update Transaction" : "Add Debit Card Transaction"}
          </Card.Title>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Transaction Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="txnDate"
                    value={form.txnDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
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

              <Col md={4}>
                <Form.Group>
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

              <Col md={6}>
                <Form.Group>
                  <Form.Label>Description</Form.Label>
                  <Form.Control
                    type="text"
                    name="description"
                    value={form.description}
                    onChange={handleChange}
                  />
                </Form.Group>
              </Col>

              <Col md={6}>
                <Form.Group>
                  <Form.Label>Debit Card ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="cardNumber"
                    value={form.cardNumber}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <div className="text-center mt-3">
              <Button type="submit" variant="primary">
                {editingId ? "Update" : "Add"} Transaction
              </Button>
              {editingId && (
                <Button variant="secondary" className="ms-2" onClick={resetForm}>
                  Cancel
                </Button>
              )}
            </div>
          </Form>
        </Card.Body>
      </Card>

      <h4 className="text-center mt-4 text-success">All Debit Card Transactions</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>Date</th>
            <th>Amount</th>
            <th>Merchant</th>
            <th>Description</th>
            <th>Debit Card ID</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {transactions.map((tx) => (
            <tr key={tx.id}>
              <td>{tx.id}</td>
              <td>{tx.txnDate}</td>
              <td>{tx.amount}</td>
              <td>{tx.merchant}</td>
              <td>{tx.description}</td>
              <td>{tx.cardNumber}</td>
              <td>
                <Button
                  size="sm"
                  variant="info"
                  onClick={() => handleEdit(tx)}
                  className="me-2"
                >
                  Edit
                </Button>
                <Button
                  size="sm"
                  variant="danger"
                  onClick={() => handleDelete(tx.id)}
                >
                  Delete
                </Button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>
    </Container>
  );
};

export default DebitCardTransaction;
