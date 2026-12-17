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
  getAllInsurance,
  createInsurance,
  updateInsurance,
  deleteInsurance,
} from "../services/InsuranceService";

const Insurance = () => {
  const [insurances, setInsurances] = useState([]);
  const [form, setForm] = useState({
    customerId: "",
    policyType: "",
    provider: "",
    sumInsured: "",
    premium: "",
    startDate: "",
    endDate: "",
  });
  const [editingId, setEditingId] = useState(null);

  useEffect(() => {
    fetchInsurance();
  }, []);

  const fetchInsurance = () => {
    getAllInsurance()
      .then((res) => setInsurances(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const action = editingId
      ? updateInsurance(editingId, form)
      : createInsurance(form);

    action
      .then(() => {
        fetchInsurance();
        resetForm();
      })
      .catch((err) => console.error("Submit error", err));
  };

  const handleEdit = (item) => {
    setForm({
      customerId: item.customerId,
      policyType: item.policyType,
      provider: item.provider,
      sumInsured: item.sumInsured,
      premium: item.premium,
      startDate: item.startDate,
      endDate: item.endDate,
    });
    setEditingId(item.id);
  };

  const handleDelete = (id) => {
    deleteInsurance(id)
      .then(fetchInsurance)
      .catch((err) => console.error("Delete error", err));
  };

  const resetForm = () => {
    setForm({
      customerId: "",
      policyType: "",
      provider: "",
      sumInsured: "",
      premium: "",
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
            {editingId ? "Update Insurance Policy" : "Add New Insurance Policy"}
          </Card.Title>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Account ID</Form.Label>
                  <Form.Control
                    type="text"
                    name="accountId"
                    value={form.customerId}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>Policy Type</Form.Label>
                  <Form.Control
                    type="text"
                    name="policyType"
                    value={form.policyType}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>Provider</Form.Label>
                  <Form.Control
                    type="text"
                    name="provider"
                    value={form.provider}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>Sum Insured</Form.Label>
                  <Form.Control
                    type="number"
                    name="sumInsured"
                    value={form.sumInsured}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>

              <Col md={4}>
                <Form.Group>
                  <Form.Label>Premium</Form.Label>
                  <Form.Control
                    type="number"
                    name="premium"
                    value={form.premium}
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
                {editingId ? "Update" : "Add"} Policy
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

      <h4 className="text-success text-center mt-4">Insurance Policies</h4>
      <Table striped bordered hover responsive className="mt-3">
        <thead className="table-primary">
          <tr>
            <th>ID</th>
            <th>Account ID</th>
            <th>Policy Type</th>
            <th>Provider</th>
            <th>Sum Insured</th>
            <th>Premium</th>
            <th>Start</th>
            <th>End</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {insurances.map((item) => (
            <tr key={item.id}>
              <td>{item.id}</td>
              <td>{item.customerId}</td>
              <td>{item.policyType}</td>
              <td>{item.provider}</td>
              <td>{item.sumInsured}</td>
              <td>{item.premium}</td>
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

export default Insurance;
