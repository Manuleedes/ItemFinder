import React, { useEffect, useState } from "react";
import {
  Container,
  Typography,
  Grid,
  Card,
  CardContent,
  CardMedia,
  Button,
  CircularProgress,
} from "@mui/material";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import axios from "axios";

export default function LostItems() {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchLostItems = async () => {
      try {
        const res = await axios.get("http://localhost:8080/api/lost-items");
        setItems(res.data);
      } catch (err) {
        console.error("Error fetching lost items:", err);
      } finally {
        setLoading(false);
      }
    };
    fetchLostItems();
  }, []);

  return (
    <div>
      <Navbar />
      <Container className="py-5 mt-4">
        <Typography variant="h4" className="fw-bold text-center mb-4">
          Recently Reported Lost Items
        </Typography>

        {loading ? (
          <div className="d-flex justify-content-center mt-5">
            <CircularProgress />
          </div>
        ) : items.length === 0 ? (
          <Typography align="center" color="text.secondary">
            No lost items reported yet.
          </Typography>
        ) : (
          <Grid container spacing={4}>
            {items.map((item) => (
              <Grid item xs={12} md={4} key={item.id}>
                <Card className="shadow-sm h-100">
                  {item.imageUrl && (
                    <CardMedia
                      component="img"
                      height="200"
                      image={item.imageUrl}
                      alt={item.name}
                    />
                  )}
                  <CardContent>
                    <Typography variant="h6" className="fw-bold mb-2">
                      {item.name}
                    </Typography>
                    <Typography color="text.secondary" className="mb-2">
                      {item.description}
                    </Typography>
                    <Typography variant="body2" color="text.secondary">
                      <strong>Location:</strong> {item.location}
                    </Typography>
                  </CardContent>
                </Card>
              </Grid>
            ))}
          </Grid>
        )}
      </Container>
    </div>
  );
}
