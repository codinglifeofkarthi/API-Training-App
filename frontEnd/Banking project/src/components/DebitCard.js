import React, { useEffect, useState } from "react";
import {
  Container,
  Form,
  Button,
  Table,
  Card,
  Row,
  Col,
} from "react-bootstrap";
import {
  getAllDebitCards,
  createDebitCard,
  updateDebitCard,
  deleteDebitCard,
} from "../services/DebitCardService";

const DebitCard = () => {
  const [debitCards, setDebitCards] = useState([]);
  const [form, setForm] = useState({
    cardNumber: "",
    cardHolderName: "",
    expiryDate: "",
    cvv: "",
    accountId: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchDebitCards();
  }, []);

  const fetchDebitCards = () => {
    getAllDebitCards()
      .then((res) => setDebitCards(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (editingId) {
      updateDebitCard(editingId, form)
        .then(() => {
          fetchDebitCards();
          resetForm();
        })
        .catch((err) => console.error("Update error", err));
    } else {
      createDebitCard(form)
        .then(() => {
          fetchDebitCards();
          resetForm();
        })
        .catch((err) => console.error("Create error", err));
    }
  };

  const handleEdit = (card) => {
    setForm({
      cardNumber: card.cardNumber,
      cardHolderName: card.cardHolderName,
      expiryDate: card.expiryDate,
      cvv: card.cvv,
      accountId: card.accountId,
    });
    setEditingId(card.id);
  };

  const handleDelete = (id) => {
    deleteDebitCard(id)
      .then(fetchDebitCards)
      .catch((err) => console.error("Delete error", err));
  };

  const resetForm = () => {
    setForm({
      cardNumber: "",
      cardHolderName: "",
      expiryDate: "",
      cvv: "",
      accountId: "",
    });
    setEditingId(null);
  };

  return (
    <Container className="mt-4">
      <Card className="shadow-sm">
        <Card.Body>
          <Card.Title className="text-primary text-center">
            {editingId ? "Update Debit Card" : "Add Debit Card"}
          </Card.Title>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={6}>
                <Form.Group>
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

              <Col md={6}>
                <Form.Group>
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
                <Form.Group>
                  <Form.Label>Expiry Date</Form.Label>
                  <Form.Control
                    type="text"
                    name="expiryDate"
                    value={form.expiryDate}
                    placeholder="MM/YY"
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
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
                <Form.Group>
                  <Form.Label>Account ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="accountId"
                    value={form.accountId}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <div className="text-center mt-3">
              <Button type="submit" variant="primary">
                {editingId ? "Update" : "Add"} Debit Card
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

      <h4 className="text-center mt-4 text-success">All Debit Cards</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>Card Number</th>
            <th>Holder Name</th>
            <th>Expiry</th>
            <th>CVV</th>
            <th>Account ID</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {debitCards.map((card) => (
            <tr key={card.id}>
              <td>{card.id}</td>
              <td>{card.cardNumber}</td>
              <td>{card.cardHolderName}</td>
              <td>{card.expiryDate}</td>
              <td>{card.cvv}</td>
              <td>{card.accountId}</td>
              <td>
                <Button
                  size="sm"
                  variant="info"
                  onClick={() => handleEdit(card)}
                  className="me-2"
                >
                  Edit
                </Button>
                <Button
                  size="sm"
                  variant="danger"
                  onClick={() => handleDelete(card.id)}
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

export default DebitCard;
