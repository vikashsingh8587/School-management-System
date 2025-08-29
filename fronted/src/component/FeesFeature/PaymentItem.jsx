// src/components/PaymentItem.js

import React from 'react';

const PaymentItem = ({ title, date, amount }) => {
  return (
    <div className="flex justify-between items-center p-4 border border-gray-200 rounded-lg">
      <div>
        <p className="font-semibold text-gray-800">{title}</p>
        <p className="text-sm text-gray-500">{date}</p>
      </div>
      <div className="text-right">
        <p className="font-bold text-green-600">{amount}</p>
        <span className="text-xs font-medium bg-green-100 text-green-700 px-2 py-1 rounded-full">
          Completed
        </span>
      </div>
    </div>
  );
};

export default PaymentItem;