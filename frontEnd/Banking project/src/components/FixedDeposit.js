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
  getAllFixedDeposits,
  createFixedDeposit,
  updateFixedDeposit,
  deleteFixedDeposit,
} from "../services/FixedDepositService";

const FixedDeposit = () => {
  const [deposits, setDeposits] = useState([]);
  const [form, setForm] = useState({
    customerId: "",
    amount: "",
    interestRate: "",
    maturityDate: "",
    tenur: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchDeposits();
  }, []);

  const fetchDeposits = () => {
    getAllFixedDeposits()
      .then((res) => setDeposits(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const action = editingId
      ? updateFixedDeposit(editingId, form)
      : createFixedDeposit(form);
    action
      .then(() => {
        fetchDeposits();
        resetForm();
      })
      .catch((err) => console.error("Submit error", err));
  };

  const handleEdit = (fd) => {
    setForm({
      customerId: fd.customerId,
      amount: fd.amount,
      interestRate: fd.interestRate,
      maturityDate: fd.maturityDate,
      tenur: fd.tenur,
    });
    setEditingId(fd.id);
  };

  const handleDelete = (id) => {
    deleteFixedDeposit(id)
      .then(fetchDeposits)
      .catch((err) => console.error("Delete error", err));
  };

  const resetForm = () => {
    setForm({
      customerId: "",
      amount: "",
      interestRate: "",
      maturityDate: "",
      tenur: "",
    });
    setEditingId(null);
  };

  return (
    <Container className="mt-4">
      <Card className="shadow">
        <Card.Body>
          <Card.Title className="text-primary text-center">
            {editingId ? "Update Fixed Deposit" : "Add New Fixed Deposit"}
          </Card.Title>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Account ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="customerId"
                    value={form.customerId}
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
                  <Form.Label>Interest Rate (%)</Form.Label>
                  <Form.Control
                    type="number"
                    name="interestRate"
                    value={form.interestRate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={6}>
                <Form.Group>
                  <Form.Label>Tenure (months)</Form.Label>
                  <Form.Control
                    type="number"
                    name="tenur"
                    value={form.tenur}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={6}>
                <Form.Group>
                  <Form.Label>Maturity Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="maturityDate"
                    value={form.maturityDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <div className="text-center mt-3">
              <Button type="submit" variant="primary">
                {editingId ? "Update" : "Add"} Deposit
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

      <h4 className="text-success text-center mt-4">Fixed Deposit Records</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>Account ID</th>
            <th>Amount</th>
            <th>Interest Rate</th>
            <th>Tenure</th>
            <th>Maturity Date</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {deposits.map((fd) => (
            <tr key={fd.id}>
              <td>{fd.id}</td>
              <td>{fd.customerId}</td>
              <td>{fd.amount}</td>
              <td>{fd.interestRate}%</td>
              <td>{fd.tenur} months</td>
              <td>{fd.maturityDate}</td>
              <td>
                <Button
                  size="sm"
                  variant="info"
                  onClick={() => handleEdit(fd)}
                  className="me-2"
                >
                  Edit
                </Button>
                <Button
                  size="sm"
                  variant="danger"
                  onClick={() => handleDelete(fd.id)}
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

export default FixedDeposit;
