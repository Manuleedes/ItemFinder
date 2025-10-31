import React, { useEffect, useState } from "react";
import {
  Container,
  Typography,
  Grid,
  Card,
  CardContent,
  Button,
  CircularProgress,
} from "@mui/material";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import axios from "axios";

export default function AdminDashboard() {
  const [reports, setReports] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchReports = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/admin/reports");
      setReports(res.data);
    } catch (err) {
      console.error("Error fetching reports:", err);
    } finally {
      setLoading(false);
    }
  };

  const handleResolve = async (id) => {
    try {
      await axios.put(`http://localhost:8080/api/admin/reports/${id}/resolve`);
      fetchReports();
    } catch (err) {
      console.error("Error resolving report:", err);
    }
  };

  useEffect(() => {
    fetchReports();
  }, []);

  return (
    <div>
      <Navbar />
      <Container className="py-5">
        <Typography variant="h4" className="fw-bold text-center mb-4">
          Admin Dashboard 🛠️
        </Typography>

        {loading ? (
          <div className="d-flex justify-content-center mt-5">
            <CircularProgress />
          </div>
        ) : reports.length === 0 ? (
          <Typography align="center" color="text.secondary">
            No reports available.
          </Typography>
        ) : (
          <Grid container spacing={4}>
            {reports.map((report) => (
              <Grid item xs={12} md={6} key={report.id}>
                <Card className="shadow-sm">
                  <CardContent>
                    <Typography variant="h6" className="fw-bold mb-2">
                      {report.itemName}
                    </Typography>
                    <Typography color="text.secondary" className="mb-2">
                      {report.description}
                    </Typography>
                    <Typography variant="body2" color="text.secondary">
                      <strong>Reported By:</strong> {report.reportedBy}
                    </Typography>
                    <Typography variant="body2" color="text.secondary">
                      <strong>Status:</strong> {report.status}
                    </Typography>
                    {report.status !== "RESOLVED" && (
                      <Button
                        variant="contained"
                        color="success"
                        size="small"
                        sx={{ mt: 2 }}
                        onClick={() => handleResolve(report.id)}
                      >
                        Mark as Resolved
                      </Button>
                    )}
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
