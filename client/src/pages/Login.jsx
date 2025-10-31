import React, { useState, useContext } from "react";
import { Container, TextField, Button, Typography, Card, CardContent } from "@mui/material";
import { Link, useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import { AuthContext } from "../context/AuthContext";

export default function Login() {
  const [formData, setFormData] = useState({ email: "", password: "" });
  const { loginUser } = useContext(AuthContext);
  const navigate = useNavigate();

  const handleChange = (e) => setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const success = await loginUser(formData);
    if (success) navigate("/profile");
  };

  return (
    <div>
      <Navbar />
      <Container
        className="d-flex justify-content-center align-items-center"
        style={{ minHeight: "100vh" }}
      >
        <Card className="shadow p-4" style={{ maxWidth: 450, width: "100%" }}>
          <CardContent>
            <Typography variant="h4" align="center" className="fw-bold mb-3">
              Welcome Back 👋
            </Typography>
            <Typography align="center" color="text.secondary" className="mb-4">
              Login to access your account
            </Typography>
            <form onSubmit={handleSubmit}>
              <TextField
                fullWidth
                label="Email"
                name="email"
                type="email"
                margin="normal"
                value={formData.email}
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
                Login
              </Button>
            </form>
            <Typography align="center" sx={{ mt: 3 }}>
              Don't have an account?{" "}
              <Link to="/register" className="text-decoration-none">
                Register
              </Link>
            </Typography>
          </CardContent>
        </Card>
      </Container>
    </div>
  );
}
