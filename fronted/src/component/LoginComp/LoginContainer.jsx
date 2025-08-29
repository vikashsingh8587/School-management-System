import React, { useState } from "react";
import LoginUi from "./LoginUi";
import { useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";
import axios from "axios";
import { Navigate } from "react-router-dom";

function LoginContainer() {
    const navigate = useNavigate();
    const [userId, setUserId] = useState(null);
    const [message,  setMessage] = useState();
    const handleLogin = async ({ userId, password }) => {
        try {

            const loginUrl = `${import.meta.env.VITE_API_URL}/public/log-in`;
            const response = await axios.post(loginUrl, { userId, password });
            const token = response.data.token;
            localStorage.setItem("token", token);
            const decoded = jwtDecode(token);
            const role = decoded.role;
            console.log(role)


            if (role === "STUDENT") {
                navigate("/student-dashboard");
            } 
            else if (role === "TEACHER") {
                navigate("/TeacherDashboard");
            }
             else if (role === "ADMIN") {
                navigate("/AdminDashboard");
            }

            setMessage("Login successful ✅");
        } catch (error) {
            if (error.response) {
                setMessage(`Error: ${error.response.data}`);
            } else {
                setMessage("Login failed. Please try again later.");
            }
            console.error("Login failed:", error);
        }

       
};





return <LoginUi onLogin={handleLogin} message={message} />;
}

export default LoginContainer;
