import React, { useState, useEffect } from "react";
import { Form, Button, Table, Container, Row, Col, Card } from "react-bootstrap";
import {
  getAllCreditCardPayments,
  createCreditCardPayment,
  updateCreditCardPayment,
  deleteCreditCardPayment,
} from "../services/CreditCardPaymentService";

function CreditCardPayment() {
  const [payments, setPayments] = useState([]);
  const [form, setForm] = useState({
    cardNumber: "",
    amount: "",
    paymentDate: "",
    paymentMethod: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchPayments();
  }, []);

  const fetchPayments = () => {
    getAllCreditCardPayments()
      .then((res) => setPayments(res.data))
      .catch((err) => console.error("Error fetching payments", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const resetForm = () => {
    setForm({
      cardNumber: "",
      amount: "",
      paymentDate: "",
      paymentMethod: "",
    });
    setEditingId(null);
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const request = editingId
      ? updateCreditCardPayment(editingId, form)
      : createCreditCardPayment(form);

    request
      .then(() => {
        fetchPayments();
        resetForm();
      })
      .catch((err) => console.error("Save error", err));
  };

  const handleEdit = (payment) => {
    setEditingId(payment.id);
    setForm({
      cardNumber: payment.cardNumber,
      amount: payment.amount,
      paymentDate: payment.paymentDate,
      paymentMethod: payment.paymentMethod,
    });
  };

  const handleDelete = (id) => {
    deleteCreditCardPayment(id)
      .then(() => fetchPayments())
      .catch((err) => console.error("Delete error", err));
  };

  return (
    <Container className="mt-4">
      <Card>
        <Card.Header className="bg-primary text-white text-center">
          Credit Card Payment Management
        </Card.Header>
        <Card.Body>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={3}>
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
              <Col md={3}>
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
                  <Form.Label>Payment Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="paymentDate"
                    value={form.paymentDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={3}>
                <Form.Group className="mb-3">
                  <Form.Label>Payment Method</Form.Label>
                  <Form.Control
                    type="text"
                    name="paymentMethod"
                    value={form.paymentMethod}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Button variant="success" type="submit" className="me-2">
              {editingId ? "Update" : "Add"}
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
        <Card.Header className="bg-dark text-white">All Credit Card Payments</Card.Header>
        <Card.Body>
          <Table striped bordered hover responsive>
            <thead className="table-primary">
              <tr>
                <th>ID</th>
                <th>Credit Card ID</th>
                <th>Amount</th>
                <th>Payment Date</th>
                <th>Method</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {payments.map((payment) => (
                <tr key={payment.id}>
                  <td>{payment.id}</td>
                  <td>{payment.cardNumber}</td>
                  <td>{payment.amount}</td>
                  <td>{payment.paymentDate}</td>
                  <td>{payment.paymentMethod}</td>
                  <td>
                    <Button
                      variant="warning"
                      size="sm"
                      className="me-2"
                      onClick={() => handleEdit(payment)}
                    >
                      Edit
                    </Button>
                    <Button
                      variant="danger"
                      size="sm"
                      onClick={() => handleDelete(payment.id)}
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

export default CreditCardPayment;
