import React, { useState, useContext } from "react";
import {
  Container,
  TextField,
  Button,
  Typography,
  Card,
  CardContent,
} from "@mui/material";
import { Link, useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import { AuthContext } from "../context/AuthContext";

export default function Register() {
  const [formData, setFormData] = useState({
    firstName: "",
    lastName: "",
    emailId: "",
    password: "",
  });

  const { registerUser } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleChange = (e) =>
    setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();

    // Automatically add default role before sending to backend
    const userData = { ...formData, role: "USER" };

    const success = await registerUser(userData);
    if (success) navigate("/login");
  };

  return (
    <div>
      <Navbar />
      <Container
        className="d-flex justify-content-center align-items-center"
        style={{ minHeight: "100vh" }}
      >
        <Card className="shadow p-4" style={{ maxWidth: 500, width: "100%" }}>
          <CardContent>
            <Typography variant="h4" align="center" className="fw-bold mb-3">
              Create Your Account 🚀
            </Typography>
            <Typography align="center" color="text.secondary" className="mb-4">
              Join the Lost & Found community
            </Typography>

            <form onSubmit={handleSubmit}>
              <TextField
                fullWidth
                label="First Name"
                name="firstName"
                margin="normal"
                value={formData.firstName}
                onChange={handleChange}
                required
              />
              <TextField
                fullWidth
                label="Last Name"
                name="lastName"
                margin="normal"
                value={formData.lastName}
                onChange={handleChange}
                required
              />
              <TextField
                fullWidth
                label="Email Address"
                name="emailId"
                type="email"
                margin="normal"
                value={formData.emailId}
                onChange={handleChange}
                required
              />
              <TextField
                fullWidth
                label="Password"
                name="password"
                type="password"
                margin="normal"
                value={formData.password}
                onChange={handleChange}
                required
              />

              <Button
                fullWidth
                type="submit"
                variant="contained"
                size="large"
                sx={{ mt: 3, backgroundColor: "#1976d2" }}
              >
                Register
              </Button>
            </form>

            <Typography align="center" sx={{ mt: 3 }}>
              Already have an account?{" "}
              <Link to="/login" className="text-decoration-none">
                Login
              </Link>
            </Typography>
          </CardContent>
        </Card>
      </Container>
    </div>
  );
}
