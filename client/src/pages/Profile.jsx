import React, { useContext } from "react";
import { Container, Typography, Button, Card, CardContent, Grid } from "@mui/material";
import Navbar from "../components/Navbar";
import "bootstrap/dist/css/bootstrap.min.css";
import { AuthContext } from "../context/AuthContext";

export default function Profile() {
  const { user, logoutUser } = useContext(AuthContext);

  return (
    <div>
      <Navbar />
      <Container className="py-5">
        <Typography variant="h4" className="fw-bold text-center mb-4">
          My Profile
        </Typography>

        <Card className="shadow-sm mx-auto" style={{ maxWidth: 600 }}>
          <CardContent>
            <Grid container spacing={2}>
              <Grid item xs={12}>
                <Typography variant="h6" className="fw-bold">
                  Name:
                </Typography>
                <Typography color="text.secondary">
                  {user?.name || "Anonymous"}
                </Typography>
              </Grid>

              <Grid item xs={12}>
                <Typography variant="h6" className="fw-bold">
                  Email:
                </Typography>
                <Typography color="text.secondary">
                  {user?.email || "Not provided"}
                </Typography>
              </Grid>

              <Grid item xs={12}>
                <Typography variant="h6" className="fw-bold">
                  Role:
                </Typography>
                <Typography color="text.secondary">
                  {user?.role || "User"}
                </Typography>
              </Grid>
            </Grid>

            <div className="d-flex justify-content-center mt-4">
              <Button
                variant="contained"
                color="error"
                onClick={logoutUser}
                size="large"
              >
                Logout
              </Button>
            </div>
          </CardContent>
        </Card>
      </Container>
    </div>
  );
}
