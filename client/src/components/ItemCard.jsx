
import React from "react";
import { Card, Button, Badge } from "react-bootstrap";
import { Box, Typography, Stack } from "@mui/material";
import LocationOnIcon from "@mui/icons-material/LocationOn";
import CalendarTodayIcon from "@mui/icons-material/CalendarToday";
import PhoneIcon from "@mui/icons-material/Phone";


const ItemCard = ({ item, onEdit, onDelete }) => {
  return (
    <Card className="mb-4 shadow-sm border-0 rounded-3">
      <Card.Body>
        <div className="d-flex justify-content-between align-items-start">
          <div>
            <Card.Title className="fw-bold text-primary">
              {item.itemName}
            </Card.Title>
            <Card.Text className="text-muted small mb-2">
              {item.description}
            </Card.Text>
            <Badge
              bg={
                item.status === "APPROVED"
                  ? "success"
                  : item.status === "PENDING"
                  ? "warning"
                  : "secondary"
              }
            >
              {item.status}
            </Badge>
          </div>
          <div>
            <Button
              variant="outline-primary"
              size="sm"
              className="me-2"
              onClick={() => onEdit(item)}
            >
              Edit
            </Button>
            <Button
              variant="outline-danger"
              size="sm"
              onClick={() => onDelete(item.id)}
            >
              Delete
            </Button>
          </div>
        </div>

        <hr />

                <Box sx={{ mt: 2, color: "text.secondary", fontSize: 14 }}>
            <Stack direction="row" spacing={1} alignItems="center" mb={0.5}>
                <LocationOnIcon fontSize="small" color="primary" />
                <Typography variant="body2">
                <b>Location:</b> {item.locationFound}
                </Typography>
            </Stack>

            <Stack direction="row" spacing={1} alignItems="center" mb={0.5}>
                <CalendarTodayIcon fontSize="small" color="primary" />
                <Typography variant="body2">
                <b>Posted:</b> {new Date(item.datePosted).toLocaleString()}
                </Typography>
            </Stack>

            <Stack direction="row" spacing={1} alignItems="center">
                <PhoneIcon fontSize="small" color="primary" />
                <Typography variant="body2">
                <b>Contact:</b> {item.contactInfo}
                </Typography>
            </Stack>
            </Box>
      </Card.Body>
    </Card>
  );
};

export default ItemCard;
