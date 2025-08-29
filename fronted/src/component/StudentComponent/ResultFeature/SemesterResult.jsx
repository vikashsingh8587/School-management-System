// src/components/SemesterResult.js

import React from 'react';

const SemesterResult = ({ semester, credits, achievement, gpa }) => {
  const progress = parseFloat(gpa) / 4.0 * 100; // Assuming max GPA is 4.0
  
  return (
    <div className="bg-white p-6 rounded-lg shadow-md mb-4">
      <h3 className="text-xl font-semibold text-gray-800 mb-2">{semester}</h3>
      <p className="text-gray-600 mb-2">{credits} Credits • {achievement}</p>
      <div className="bg-gray-200 rounded-full h-6 overflow-hidden relative">
        <div 
          className="bg-indigo-500 h-full rounded-full absolute left-0" 
          style={{ width: `${progress > 100 ? 100 : progress}%` }}
        ></div>
        <div className="absolute right-2 top-1/2 transform -translate-y-1/2 bg-gray-800 text-white text-xs font-bold px-2 py-1 rounded">
          {gpa} GPA
        </div>
      </div>
    </div>
  );
};

export default SemesterResult;