// src/components/FeeSummary.js

import React from 'react';

const FeeItem = ({ label, amount, colorClass = 'text-gray-900' }) => (
  <div className="flex justify-between items-center py-3">
    <p className="text-gray-600">{label}</p>
    <p className={`font-semibold ${colorClass}`}>{amount}</p>
  </div>
);

const FeeSummary = () => {
  return (
    <div className="bg-white p-6 rounded-lg shadow-md">
      <h2 className="text-xl font-bold text-gray-800">Fee Summary</h2>
      <p className="text-gray-500 mb-4">Overview of your payment status</p>
      
      <div className="space-y-1">
        <FeeItem label="Tuition Fees" amount="$12,500" />
        <FeeItem label="Laboratory Fees" amount="$800" />
        <FeeItem label="Library Fees" amount="$200" />
        <FeeItem label="Activity Fees" amount="$150" />
      </div>
      
      <hr className="my-4" />
      
      <div className="space-y-3">
        <FeeItem label="Total Due" amount="$13,650" />
        <FeeItem label="Amount Paid" amount="$11,200" colorClass="text-green-600" />
        <FeeItem label="Outstanding" amount="$2,450" colorClass="text-red-600" />
      </div>
    </div>
  );
};

export default FeeSummary;