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
  getAllLoans,
  createLoan,
  updateLoan,
  deleteLoan,
} from "../services/LoanService";

const Loan = () => {
  const [loans, setLoans] = useState([]);
  const [form, setForm] = useState({
    customerId: "",
    loanType: "",
    amount: "",
    interestRate: "",
    startDate: "",
    endDate: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchLoans();
  }, []);

  const fetchLoans = () => {
    getAllLoans()
      .then((res) => setLoans(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const action = editingId
      ? updateLoan(editingId, form)
      : createLoan(form);

    action
      .then(() => {
        fetchLoans();
        resetForm();
      })
      .catch((err) => console.error("Submit error", err));
  };

  const handleEdit = (item) => {
    setForm({
      customerId: item.customerId,
      loanType: item.loanType,
      amount: item.amount,
      interestRate: item.interestRate,
      startDate: item.startDate,
      endDate: item.endDate,
    });
    setEditingId(item.id);
  };

  const handleDelete = (id) => {
    deleteLoan(id)
      .then(fetchLoans)
      .catch((err) => console.error("Delete error", err));
  };

  const resetForm = () => {
    setForm({
      customerId: "",
      loanType: "",
      amount: "",
      interestRate: "",
      startDate: "",
      endDate: "",
    });
    setEditingId(null);
  };

  return (
    <Container className="mt-4">
      <Card className="shadow">
        <Card.Body>
          <Card.Title className="text-primary text-center">
            {editingId ? "Update Loan" : "Add New Loan"}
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
                  <Form.Label>Loan Type</Form.Label>
                  <Form.Control
                    type="text"
                    name="loanType"
                    value={form.loanType}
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
                    step="0.01"
                    name="interestRate"
                    value={form.interestRate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>Start Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="startDate"
                    value={form.startDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>End Date</Form.Label>
                  <Form.Control
                    type="date"
                    name="endDate"
                    value={form.endDate}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <div className="text-center mt-3">
              <Button type="submit" variant="primary">
                {editingId ? "Update" : "Add"} Loan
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

      <h4 className="text-success text-center mt-4">Loan Records</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>Account ID</th>
            <th>Loan Type</th>
            <th>Amount</th>
            <th>Interest Rate</th>
            <th>Start</th>
            <th>End</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {loans.map((item) => (
            <tr key={item.id}>
              <td>{item.id}</td>
              <td>{item.customerId}</td>
              <td>{item.loanType}</td>
              <td>{item.amount}</td>
              <td>{item.interestRate}%</td>
              <td>{item.startDate}</td>
              <td>{item.endDate}</td>
              <td>
                <Button
                  size="sm"
                  variant="info"
                  onClick={() => handleEdit(item)}
                  className="me-2"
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

export default Loan;
