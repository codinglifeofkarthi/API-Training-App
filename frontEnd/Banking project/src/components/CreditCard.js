import React, { useState, useEffect } from "react";
import { Form, Button, Table, Container, Row, Col, Card } from "react-bootstrap";
import {
  getAllCreditCards,
  createCreditCard,
  updateCreditCard,
  deleteCreditCard,
} from "../services/CreditCardService";

function CreditCard() {
  const [creditCards, setCreditCards] = useState([]);
  const [form, setForm] = useState({
    cardNumber: "",
    cardHolderName: "",
    expiryDate: "",
    cvv: "",
    creditLimit: "",
    balance: "",
  });
  const [editingId, setEditingId] = useState(null);

  const fetchCreditCards = () => {
    getAllCreditCards()
      .then((res) => setCreditCards(res.data))
      .catch((err) => console.error("Error fetching credit cards", err));
  };

  useEffect(() => {
    fetchCreditCards();
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const resetForm = () => {
    setForm({
      cardNumber: "",
      cardHolderName: "",
      expiryDate: "",
      cvv: "",
      creditLimit: "",
      balance: "",
    });
    setEditingId(null);
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const request = editingId
      ? updateCreditCard(editingId, form)
      : createCreditCard(form);

    request
      .then(() => {
        fetchCreditCards();
        resetForm();
      })
      .catch((err) => console.error("Save error", err));
  };

  const handleEdit = (card) => {
    setEditingId(card.id);
    setForm({
      cardNumber: card.cardNumber,
      cardHolderName: card.cardHolderName,
      expiryDate: card.expiryDate,
      cvv: card.cvv,
      creditLimit: card.creditLimit,
      balance: card.balance,
    });
  };

  const handleDelete = (id) => {
    deleteCreditCard(id)
      .then(() => fetchCreditCards())
      .catch((err) => console.error("Delete error", err));
  };

  return (
    <Container className="mt-4">
      <Card>
        <Card.Header as="h4" className="text-center text-white bg-primary">
          Credit Card Management
        </Card.Header>
        <Card.Body>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>Card Number</Form.Label>
                  <Form.Control
                    type="text"
                    name="cardNumber"
                    value={form.cardNumber}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>Card Holder Name</Form.Label>
                  <Form.Control
                    type="text"
                    name="cardHolderName"
                    value={form.cardHolderName}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>Expiry Date</Form.Label>
                  <Form.Control
                    type="text"
                    name="expiryDate"
                    value={form.expiryDate}
                    onChange={handleChange}
                    placeholder="MM/YY"
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Row>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>CVV</Form.Label>
                  <Form.Control
                    type="text"
                    name="cvv"
                    value={form.cvv}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>Credit Limit</Form.Label>
                  <Form.Control
                    type="number"
                    name="creditLimit"
                    value={form.creditLimit}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group className="mb-3">
                  <Form.Label>Current Balance</Form.Label>
                  <Form.Control
                    type="number"
                    name="balance"
                    value={form.balance}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Button type="submit" className="me-2" variant="success">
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
        <Card.Header as="h5" className="text-white bg-dark">
          All Credit Cards
        </Card.Header>
        <Card.Body>
          <Table striped bordered hover responsive>
            <thead className="table-primary">
              <tr>
                <th>ID</th>
                <th>Card Number</th>
                <th>Holder Name</th>
                <th>Expiry</th>
                <th>CVV</th>
                <th>Limit</th>
                <th>Balance</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {creditCards.map((card) => (
                <tr key={card.id}>
                  <td>{card.id}</td>
                  <td>{card.cardNumber}</td>
                  <td>{card.cardHolderName}</td>
                  <td>{card.expiryDate}</td>
                  <td>{card.cvv}</td>
                  <td>{card.creditLimit}</td>
                  <td>{card.balance}</td>
                  <td>
                    <Button
                      variant="warning"
                      size="sm"
                      className="me-2"
                      onClick={() => handleEdit(card)}
                    >
                      Edit
                    </Button>
                    <Button
                      variant="danger"
                      size="sm"
                      onClick={() => handleDelete(card.id)}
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

export default CreditCard;
