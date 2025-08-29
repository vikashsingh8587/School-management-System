import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";
import axios from "axios";

function LogIn({ onLogin,message }) {

    const [userId, setUserId] = useState("");
    const [password, setPassword] = useState("");

    const handleLogin =  (e) => {
        e.preventDefault();
        onLogin({ userId, password });
    }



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
