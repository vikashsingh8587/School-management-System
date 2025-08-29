import React from 'react';

import { Link } from 'react-router-dom';
import LoginContainer from './component/LoginComp/LoginContainer';

function HomePage() {
  return (
    // Poore page ke liye background aur center alignment
    <div className="min-h-screen bg-gray-100 flex flex-col justify-center items-center">
      <div className="max-w-md w-full mx-auto">
        <div className="text-center mb-8">
          <h1 className="text-4xl font-extrabold text-gray-800">Welcome to Our Website</h1>
          <p className="text-gray-500 mt-2">Please log in to continue</p>
        </div>

        {/* LoginForm Component */}
        <LoginContainer />

        <p className="text-center mt-6 text-gray-600">
          Don't have an account?{' '}
          <Link to="/signup" className="font-semibold text-blue-600 hover:underline">
            Sign Up here
          </Link>
        </p>
      </div>
    </div>
  );
}

export default HomePage;