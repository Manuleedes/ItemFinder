import React, { createContext, useState, useEffect } from "react";
import axios from "axios";

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [token, setToken] = useState(localStorage.getItem("token") || null);

  // Base URLs
  const AUTH_API = "http://localhost:8080/auth";
  const PROFILE_API = "http://localhost:8080/api/v1/profile";

 
  useEffect(() => {
    if (token) {
      axios.defaults.headers.common["Authorization"] = `Bearer ${token}`;
    } else {
      delete axios.defaults.headers.common["Authorization"];
    }
  }, [token]);

 
  const loginUser = async ({ emailId, password }) => {
    try {
      const res = await axios.post(`${AUTH_API}/login`, { emailId, password });
      const jwtToken = res.data.token;

    
      localStorage.setItem("token", jwtToken);
      setToken(jwtToken);

      
      await fetchProfile(jwtToken);

      console.log("Login successful");
      return true;
    } catch (error) {
      console.error(" Login failed:", error.response?.data || error.message);
      return false;
    }
  };


  const registerUser = async (userData) => {
    try {
      await axios.post(`${AUTH_API}/register`, userData);
      console.log("User registered successfully");
      return true;
    } catch (error) {
      console.error(" Registration failed:", error.response?.data || error.message);
      return false;
    }
  };

  
  const fetchProfile = async (jwtOverride = null) => {
    try {
      const headers = jwtOverride
        ? { Authorization: `Bearer ${jwtOverride}` }
        : undefined;

      const res = await axios.get(`${PROFILE_API}`, { headers });
      setUser(res.data);
    } catch (err) {
      console.error(" Failed to fetch user profile:", err);
      logoutUser();
    }
  };


  const updateProfile = async (updatedUser) => {
    try {
      const res = await axios.put(`${PROFILE_API}`, updatedUser);
      setUser(res.data);
      console.log("Profile updated successfully");
      return true;
    } catch (err) {
      console.error("Failed to update profile:", err);
      return false;
    }
  };


  const logoutUser = () => {
    localStorage.removeItem("token");
    setUser(null);
    setToken(null);
  };

 
  useEffect(() => {
    if (token) fetchProfile();
  }, [token]);

  return (
    <AuthContext.Provider
      value={{
        user,
        token,
        loginUser,
        registerUser,
        updateProfile,
        logoutUser,
        isAuthenticated: !!token,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};

