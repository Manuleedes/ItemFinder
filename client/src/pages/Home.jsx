import { Container, Button, Grid, Typography, Card, CardContent } from "@mui/material";
import { Link } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import Navbar from "../components/Navbar";

export default function Home() {
  return (
    <div>
      <Navbar />
      <section
        className="bg-light text-center d-flex flex-column justify-content-center align-items-center"
        style={{ height: "100vh" }}
      >
        <Container maxWidth="md">
          <Typography variant="h3" className="fw-bold mb-3" gutterBottom>
            Reconnect People with Their Lost Items
          </Typography>
          <Typography variant="h6" color="text.secondary" paragraph>
            A smart way to report, find, and return lost items effortlessly.
            Join the community and make someone’s day better!
          </Typography>

          <div className="mt-4 d-flex justify-content-center gap-3">
            <Button
              component={Link}
              to="/register"
              variant="contained"
              size="large"
              sx={{ backgroundColor: "#1976d2" }}
            >
              Get Started
            </Button>
            <Button component={Link} to="/login" variant="outlined" size="large">
              Login
            </Button>
          </div>
        </Container>
      </section>

      {/* Features Section */}
      <section className="py-5">
        <Container>
          <Typography variant="h4" className="text-center fw-bold mb-5">
            Why Use Lost & Found?
          </Typography>
          <Grid container spacing={4}>
            {[
              {
                title: "Fast Reporting",
                desc: "Report your lost or found items quickly and efficiently.",
              },
              {
                title: "Verified Users",
                desc: "All users are verified for safe and secure exchanges.",
              },
              {
                title: "Smart Matching",
                desc: "Our system links lost and found reports automatically.",
              },
            ].map((feature, index) => (
              <Grid item xs={12} md={4} key={index}>
                <Card className="shadow-sm h-100">
                  <CardContent>
                    <Typography variant="h6" className="fw-bold mb-2">
                      {feature.title}
                    </Typography>
                    <Typography color="text.secondary">{feature.desc}</Typography>
                  </CardContent>
                </Card>
              </Grid>
            ))}
          </Grid>
        </Container>
      </section>

      {/* CTA Section */}
      <section className="bg-primary text-white text-center py-5">
        <Container>
          <Typography variant="h4" className="fw-bold mb-3">
            Ready to Help Someone Find Their Lost Item?
          </Typography>
          <Typography variant="h6" className="mb-4">
            Join now and be part of a community that cares.
          </Typography>
          <Button
            component={Link}
            to="/register"
            variant="contained"
            color="secondary"
            size="large"
          >
            Join Now
          </Button>
        </Container>
      </section>

      {/* Footer */}
      <footer className="bg-dark text-white text-center py-4 mt-5">
        <Container>
          <Typography variant="body2">
            © {new Date().getFullYear()} Lost & Found | Built with React + Spring Boot @engineer Lidigu
          </Typography>
        </Container>
      </footer>
    </div>
  );
}


