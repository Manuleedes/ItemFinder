// src/components/NotificationToast.js
import React from "react";
import { Toast, ToastContainer } from "react-bootstrap";

const NotificationToast = ({ show, message, type, onClose }) => {
  const bgColor =
    type === "success" ? "success" : type === "error" ? "danger" : "info";

  return (
    <ToastContainer position="top-end" className="p-3">
      <Toast
        onClose={onClose}
        show={show}
        delay={4000}
        autohide
        bg={bgColor}
      >
        <Toast.Header>
          <strong className="me-auto">
            {type === "success"
              ? " Success"
              : type === "error"
              ? " Error"
              : " Info"}
          </strong>
        </Toast.Header>
        <Toast.Body className="text-white">{message}</Toast.Body>
      </Toast>
    </ToastContainer>
  );
};

export default NotificationToast;
