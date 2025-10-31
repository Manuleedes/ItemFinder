import React, { useState } from "react";
import {
  Container,
  TextField,
  Button,
  Typography,
  Card,
  CardContent,
} from "@mui/material";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import axios from "axios";

export default function ReportFound() {
  const [formData, setFormData] = useState({
    name: "",
    description: "",
    location: "",
    imageUrl: "",
  });
  const [success, setSuccess] = useState(false);

  const handleChange = (e) =>
    setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post("http://localhost:8080/api/found-items", formData);
      setSuccess(true);
      setFormData({ name: "", description: "", location: "", imageUrl: "" });
    } catch (error) {
      console.error("Error reporting found item:", error);
    }
  };

  return (
    <div>
      <Navbar />
      <Container
        className="d-flex justify-content-center align-items-center"
        style={{ minHeight: "100vh" }}
      >
        <Card className="shadow p-4" style={{ maxWidth: 600, width: "100%" }}>
          <CardContent>
            <Typography variant="h4" align="center" className="fw-bold mb-3">
              Report a Found Item 🕵️‍♂️
            </Typography>
            <Typography align="center" color="text.secondary" className="mb-4">
              Help reunite people with their belongings
            </Typography>
            {success && (
              <Typography
                align="center"
                sx={{ mb: 2 }}
                color="success.main"
              >
                Item reported successfully!
              </Typography>
            )}
            <form onSubmit={handleSubmit}>
              <TextField
                fullWidth
                label="Item Name"
                name="name"
                margin="normal"
                value={formData.name}
                onChange={handleChange}
                required
              />
              <TextField
              
                fullWidth
                label="Description"
                name="description"
                margin="normal"
                multiline
                rows={3}
                value={formData.description}
                onChange={handleChange}
                required
              />

              <TextField
                fullWidth
                label="Location Found"
                name="location"
                margin="normal"
                value={formData.location}
                onChange={handleChange}
                required
              />

              <TextField
                fullWidth
                label="Image URL (optional)"
                name="imageUrl"
                margin="normal"
                value={formData.imageUrl}
                onChange={handleChange}
              />
              <Button
                fullWidth
                type="submit"
                variant="contained"
                size="large"
                sx={{ mt: 3, backgroundColor: "#1976d2" }}
              >
                Submit Report
              </Button>
            </form>
          </CardContent>
        </Card>
      </Container>
    </div>
  );
}
