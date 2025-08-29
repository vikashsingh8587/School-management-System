import React from 'react';
import { Link } from 'react-router-dom';

function SignUp() {
  return (
    // Same layout as HomePage for consistency
    <div className="min-h-screen bg-gray-100 flex flex-col justify-center items-center">
      <div className="max-w-md w-full mx-auto text-center bg-white p-8 rounded-xl shadow-lg">
        <h1 className="text-4xl font-extrabold text-gray-800">Create Your Account</h1>
        <p className="text-gray-500 mt-4">
          This is where your amazing sign-up form will be.
        </p>
        
        {/* Aap yahan par sign up form add kar sakte hain */}

        <Link 
          to="/" 
          className="mt-8 inline-block font-semibold text-blue-600 hover:underline"
        >
          &larr; Go back to Home
        </Link>
      </div>
    </div>
  );
}

export default SignUp;