import React, { useEffect, useState } from "react";
import {
  Form,
  Button,
  Table,
  Container,
  Row,
  Col,
  Card,
  Alert,
} from "react-bootstrap";
import {
  getAllAccounts,
  createAccount,
  updateAccount,
  deleteAccount,
} from "../services/AccountService";

function Account() {
  const [accounts, setAccounts] = useState([]);
  const [form, setForm] = useState({
    customerId: "",
    accountType: "",
    balance: "",
    branch: "",
    ifscCode: "",
    address: "",
    password: "",
    mobileBankingEnabled: false,
    passbookRequested: false,
  });
  const [editingId, setEditingId] = useState(null);
  const [viewingAccount, setViewingAccount] = useState(null);
  const [message, setMessage] = useState("");

  useEffect(() => {
    fetchAccounts();
  }, []);

  const fetchAccounts = () => {
    getAllAccounts()
      .then((res) => setAccounts(res.data))
      .catch((err) => console.error("Fetch error", err));
  };

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    const val = type === "checkbox" ? checked : value;
    setForm({ ...form, [name]: val });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (editingId) {
      updateAccount(editingId, form)
        .then(() => {
          setMessage("Account updated successfully");
          fetchAccounts();
          resetForm();
        })
        .catch((err) => console.error("Update error", err));
    } else {
      createAccount(form)
        .then(() => {
          setMessage("Account created successfully");
          fetchAccounts();
          resetForm();
        })
        .catch((err) => console.error("Create error", err));
    }
  };

  const handleEdit = (account) => {
    setEditingId(account.id);
    setForm({ ...account });
    setViewingAccount(null);
  };

  const handleDelete = (id) => {
    deleteAccount(id)
      .then(() => {
        setMessage("Account deleted successfully");
        fetchAccounts();
      })
      .catch((err) => console.error("Delete error", err));
  };

  const handleView = (account) => {
    setViewingAccount(account);
    resetForm();
  };

  const resetForm = () => {
    setForm({
      customerId: "",
      accountType: "",
      balance: "",
      branch: "",
      ifscCode: "",
      address: "",
      password: "",
      mobileBankingEnabled: false,
      passbookRequested: false,
    });
    setEditingId(null);
  };

  return (
    <Container>
      <h2 className="text-center my-4 text-primary">SCB Account Management</h2>
      {message && <Alert variant="success">{message}</Alert>}

      <Card className="mb-4">
        <Card.Body>
          <Form onSubmit={handleSubmit}>
            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Customer ID</Form.Label>
                  <Form.Control
                    name="customerId"
                    type="number"
                    value={form.customerId}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Account Type</Form.Label>
                  <Form.Control
                    name="accountType"
                    value={form.accountType}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Balance</Form.Label>
                  <Form.Control
                    name="balance"
                    type="number"
                    value={form.balance}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Branch</Form.Label>
                  <Form.Control
                    name="branch"
                    value={form.branch}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>IFSC Code</Form.Label>
                  <Form.Control
                    name="ifscCode"
                    value={form.ifscCode}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Address</Form.Label>
                  <Form.Control
                    name="address"
                    value={form.address}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>

            <Row>
              <Col md={4}>
                <Form.Group>
                  <Form.Label>Password</Form.Label>
                  <Form.Control
                    name="password"
                    type="password"
                    value={form.password}
                    onChange={handleChange}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={4} className="d-flex align-items-center">
                <Form.Check
                  label="Mobile Banking Enabled"
                  name="mobileBankingEnabled"
                  checked={form.mobileBankingEnabled}
                  onChange={handleChange}
                />
              </Col>
              <Col md={4} className="d-flex align-items-center">
                <Form.Check
                  label="Passbook Requested"
                  name="passbookRequested"
                  checked={form.passbookRequested}
                  onChange={handleChange}
                />
              </Col>
            </Row>

            <div className="mt-3">
              <Button variant="primary" type="submit">
                {editingId ? "Update" : "Add"} Account
              </Button>{" "}
              {editingId && <Button onClick={resetForm}>Cancel</Button>}
            </div>
          </Form>
        </Card.Body>
      </Card>
    
      <Table striped bordered hover responsive>
        <thead>
          <tr>
            <th>ID</th>
            <th>Customer ID</th>
            <th>Type</th>
            <th>Balance</th>
            <th>Branch</th>
            <th>IFSC</th>
            <th>Address</th>
            <th>MobileBanking</th>
            <th>Passbook</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          { Array.isArray(accounts) && accounts.map((acc) => (
            <tr key={acc.id}>
              <td>{acc.id}</td>
              <td>{acc.customerId}</td>
              <td>{acc.accountType}</td>
              <td>{acc.balance}</td>
              <td>{acc.branch}</td>
              <td>{acc.ifscCode}</td>
              <td>{acc.address}</td>
              <td>{acc.mobileBankingEnabled ? "Yes" : "No"}</td>
              <td>{acc.passbookRequested ? "Yes" : "No"}</td>
              <td>
                <Button
                  variant="info"
                  size="sm"
                  onClick={() => handleView(acc)}
                >
                  View
                </Button>{" "}
                <Button
                  variant="warning"
                  size="sm"
                  onClick={() => handleEdit(acc)}
                >
                  Edit
                </Button>{" "}
                <Button
                  variant="danger"
                  size="sm"
                  onClick={() => handleDelete(acc.id)}
                >
                  Delete
                </Button>
              </td>
            </tr>
          ))}
        </tbody>
      </Table>

      {viewingAccount && (
        <Card className="mt-4">
          <Card.Header>Account Details</Card.Header>
          <Card.Body>
            <p><strong>ID:</strong> {viewingAccount.id}</p>
            <p><strong>Custmer Id:</strong> {viewingAccount.customerId}</p>
            <p><strong>Type:</strong> {viewingAccount.accountType}</p>
            <p><strong>Balance:</strong> {viewingAccount.balance}</p>
            <p><strong>Branch:</strong> {viewingAccount.branch}</p>
            <p><strong>IFSC code:</strong> {viewingAccount.ifscCode}</p>
            <p><strong>Address:</strong> {viewingAccount.address}</p>
          </Card.Body>
        </Card>
      )}
    </Container>
  );
}

export default Account;
