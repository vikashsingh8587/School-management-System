import React, { useState } from "react";
import { useNavigate } from "react-router-dom"; 
import { jwtDecode } from "jwt-decode";  
import axios from "axios";

function LogIn({onLogin}) {
  const navigate = useNavigate();
  const [userId, setUserId] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");
  const handleLogin=async(e)=>{
    e.preventDefault();
    onLogin({userId,password});
  }

  const handleLogin = async (event) => {
    event.preventDefault();
    setMessage("");
    try {
      const loginUrl = `${import.meta.env.VITE_API_URL}/public/log-in`;
      const response = await axios.post(loginUrl, { userId, password });

      // Token nikalna
      const token = response.data.token;
      
      localStorage.setItem("token",token);

      // JWT decode
      const decoded = jwtDecode(token);
      const role = decoded.role;

      
      if (role === "STUDENT") {
        navigate("/student-dashboard");
      } else if (role === "TEACHER") {
        navigate("/TeacherDashboard");
      } else if (role === "ADMIN") {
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

  return (
    <form
      onSubmit={handleLogin}
      className="flex flex-col gap-4 max-w-sm mx-auto mt-8 p-6 bg-white rounded-lg shadow-md"
    >
      <h2 className="text-2xl font-bold text-center text-gray-800">Login</h2>
      <div>
        <label className="block text-left text-gray-700 mb-1">UserId:</label>
        <input
          type="text"
          placeholder="Enter your userId"
          className="w-full p-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-500"
          value={userId}
          onChange={(e) => setUserId(e.target.value)}
        />
      </div>
      <div>
        <label className="block text-left text-gray-700 mb-1">Password:</label>
        <input
          type="password"
          placeholder="Enter your password"
          className="w-full p-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-blue-500"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
      </div>
      <button
        type="submit"
        className="w-full p-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 transition-colors"
      >
        Login
      </button>
      {message && <p className="text-center text-red-500">{message}</p>}
    </form>
  );
}

export default LogIn;
