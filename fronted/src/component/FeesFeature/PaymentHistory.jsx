// src/components/PaymentHistory.js

import React from 'react';
import PaymentItem from './PaymentItem';

const payments = [
  { title: 'Tuition Payment', date: 'January 15, 2024', amount: '$5,600' },
  { title: 'Lab Fees', date: 'December 10, 2023', amount: '$800' },
  { title: 'Partial Payment', date: 'November 20, 2023', amount: '$4,800' },
];

const PaymentHistory = () => {
  return (
    <div className="bg-white p-6 rounded-lg shadow-md">
      <h2 className="text-xl font-bold text-gray-800">Payment History</h2>
      <p className="text-gray-500 mb-4">Recent transactions</p>
      <div className="space-y-4">
        {payments.map((payment, index) => (
          <PaymentItem 
            key={index}
            title={payment.title}
            date={payment.date}
            amount={payment.amount}
          />
        ))}
      </div>
    </div>
  );
};

export default PaymentHistory;