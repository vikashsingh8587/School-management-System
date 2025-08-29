// src/components/AcademicResults.js

import React from 'react';
import StatCard from './StatCard';
import SemesterResult from './SemesterResult';

const AcademicResults = () => {
  return (
    <div className="bg-gray-100 min-h-screen p-4 sm:p-6 lg:p-8">
      <div className="max-w-7xl mx-auto">
        <div className="mb-8">
          <h2 className="text-2xl font-bold text-gray-800 mb-1">Academic Results</h2>
          <p className="text-gray-500">Your semester and cumulative results</p>
        </div>
        
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          <StatCard value="3.85" label="Cumulative GPA" />
          <StatCard value="89/120" label="Credits Completed" />
          <StatCard value="74%" label="Degree Progress" />
        </div>
        
        <div className="mb-6">
          <h3 className="text-xl font-semibold text-gray-800 mb-3">Semester Results</h3>
          <SemesterResult 
            semester="Fall 2023"
            credits="15"
            achievement="Dean's List"
            gpa="3.67"
          />
          <SemesterResult 
            semester="Spring 2023"
            credits="18"
            achievement="Magna Cum Laude"
            gpa="3.92"
          />
          <SemesterResult 
            semester="Fall 2022"
            credits="16"
            achievement=""
            gpa="3.45"
          />
          {/* Aur bhi semesters agar ho toh yahan add kar sakte hain */}
        </div>
      </div>
    </div>
  );
};

export default AcademicResults;