// src/components/PaymentDueAlert.js

import React from 'react';

const PaymentDueAlert = () => {
  return (
    <div className="bg-red-50 border-l-4 border-red-500 p-4 rounded-md shadow-md">
      <div className="flex items-start">
        <div className="flex-shrink-0">
           {/* SVG Icon for alert */}
          <svg className="h-6 w-6 text-red-500" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </div>
        <div className="ml-3 flex-1">
          <p className="text-lg font-bold text-red-700">Payment Due</p>
          <p className="text-sm text-red-600 mt-1">
            $2,450 due by March 15, 2024
          </p>
          <button className="mt-4 bg-gray-800 text-white font-bold py-2 px-4 rounded-lg hover:bg-gray-700 transition-colors">
            Make Payment
          </button>
        </div>
      </div>
    </div>
  );
};

export default PaymentDueAlert;