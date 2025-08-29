// src/components/StatCard.js

import React from 'react';

const StatCard = ({ value, label }) => {
  return (
    <div className="bg-white p-6 rounded-lg shadow-md text-center">
      <div className="text-3xl font-bold text-gray-800">{value}</div>
      <div className="text-gray-500 mt-2">{label}</div>
    </div>
  );
};

export default StatCard;