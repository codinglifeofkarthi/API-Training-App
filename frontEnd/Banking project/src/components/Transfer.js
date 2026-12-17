import React, { useEffect, useState } from "react";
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
  getAllTransfers,
  createTransfer,
  updateTransfer,
  deleteTransfer,
} from "../services/TransferService";

const Transfer = () => {
  const [transfers, setTransfers] = useState([]);
  const [form, setForm] = useState({
    fromAccountId: "",
    toAccountId: "",
    amount: "",
    transferDate: "",
    description: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchTransfers();
  }, []);

  const fetchTransfers = () => {
    getAllTransfers()
      .then((res) => setTransfers(res.data))
      .catch((err) => console.error("Error fetching transfers", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const action = editingId
      ? updateTransfer(editingId, form)
      : createTransfer(form);

    action
      .then(() => {
        fetchTransfers();
        resetForm();
      })
      .catch((err) => console.error("Error saving transfer", err));
  };

  const handleEdit = (item) => {
    setForm({
      fromAccountId: item.fromAccountId,
      toAccountId: item.toAccountId,
      amount: item.amount,
      transferDate: item.transferDate,
      description: item.description,
    });
    setEditingId(item.id);
  };

  const handleDelete = (id) => {
    deleteTransfer(id)
      .then(fetchTransfers)
      .catch((err) => console.error("Error deleting transfer", err));
  };

  const resetForm = () => {
    setForm({
      fromAccountId: "",
      toAccountId: "",
      amount: "",
      transferDate: "",
      description: "",
    });
    setEditingId(null);
  };

  return (
    <Container className="mt-4">
      <Card className="shadow">
        <Card.Body>
          <Card.Title className="text-primary text-center">
            {editingId ? "Update Transfer" : "New Transfer"}
          </Card.Title>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>From Account ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="fromAccountId"
                    value={form.fromAccountId}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>To Account ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="toAccountId"
                    value={form.toAccountId}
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

              <Col md={6}>
                <Form.Group>
                  <Form.Label>Transfer Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="transferDate"
                    value={form.transferDate}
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
            </Row>

            <div className="text-center mt-3">
              <Button type="submit" variant="primary">
                {editingId ? "Update" : "Transfer"}
              </Button>
              {editingId && (
                <Button
                  variant="secondary"
                  className="ms-2"
                  onClick={resetForm}
                >
                  Cancel
                </Button>
              )}
            </div>
          </Form>
        </Card.Body>
      </Card>

      <h4 className="text-success text-center mt-4">Transfer History</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>From</th>
            <th>To</th>
            <th>Amount</th>
            <th>Date</th>
            <th>Description</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {transfers.map((item) => (
            <tr key={item.id}>
              <td>{item.id}</td>
              <td>{item.fromAccountId}</td>
              <td>{item.toAccountId}</td>
              <td>{item.amount}</td>
              <td>{item.transferDate}</td>
              <td>{item.description}</td>
              <td>
                <Button
                  size="sm"
                  variant="info"
                  className="me-2"
                  onClick={() => handleEdit(item)}
                >
                  Edit
                </Button>
                <Button
                  size="sm"
                  variant="danger"
                  onClick={() => handleDelete(item.id)}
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

export default Transfer;
