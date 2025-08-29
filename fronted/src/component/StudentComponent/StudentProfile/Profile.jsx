import React from 'react';


const InfoRow = ({ label, value }) => (
  <div className="grid grid-cols-3 gap-4 py-2">
    <dt className="text-sm font-semibold text-gray-600">{label}</dt>
    <dd className="text-sm text-gray-800 col-span-2">{value || 'N/A'}</dd>
  </div>
);

function Profile({ studentData }) {
  // Safety check: Jab tak data load na ho, loading dikhayein
  if (!studentData) {
    return <div>Loading profile data...</div>;
  }

  // Sahi prop 'studentData' se destructure karein
  const { personalinfo: personal, academic, student: studentInfo, photoBase64 } = studentData;

  const personalInfo = [
    { label: 'Email:', value: personal?.email },
    { label: 'Phone:', value: personal?.phone },
    { label: 'Date of Birth:', value: personal?.dob },
    { label: 'Address:', value: `${personal?.address || ''}, ${personal?.city || ''}` },
  ];
  console.log("Personal Info:", personalInfo);



  const academicInfo = [
    { label: 'Major:', value: academic?.major },
    { label: 'Year:', value: academic?.yearofgradu },
    { label: 'Enrollment Date:', value: academic?.enrollementDate},
    { label: 'Expected Graduation:', value: academic?.expectedCompletion },
  ];

  return (
    <div className="bg-gray-50 min-h-screen flex w-full items-center justify-center ">
      <div className="w-full max-w-4xl bg-white rounded-xl border border-gray-200 shadow-sm overflow-hidden">
        
        <div className="p-6 border-b border-gray-200">
          <h2 className="text-xl font-bold text-gray-800">Profile Information</h2>
          <p className="mt-1 text-sm text-gray-500">Your personal and academic details</p>
        </div>

        <div className="p-6 flex items-center gap-5">
          <img
            src={`data:image/jpeg;base64,${photoBase64}`}
            alt="Profile"
            className="w-20 h-20 rounded-full object-cover border-2 border-blue-500"
          />
          <div>
            <h3 className="text-lg font-bold text-gray-900">{studentInfo?.studentName || 'Student Name'}</h3>
            <p className="text-sm text-gray-600">{academic?.major || 'Major'}</p>
            <p className="text-xs text-gray-500 mt-1">Student ID: {studentInfo?.studentId || 'N/A'}</p>
          </div>
        </div>

        <div className="p-6 grid grid-cols-1 md:grid-cols-2 gap-x-12 gap-y-8">
          
          <div>
            <h4 className="text-base font-bold text-gray-800 mb-4">Personal Information</h4>
            <dl>
              {personalInfo.map((info) => (
                <InfoRow key={info.label} label={info.label} value={info.value} />
              ))}
            </dl>
          </div>

          <div>
            <h4 className="text-base font-bold text-gray-800 mb-4">Academic Information</h4>
            <dl>
              {academicInfo.map((info) => (
                <InfoRow key={info.label} label={info.label} value={info.value} />
              ))}
            </dl>
          </div>

        </div>
      </div>
    </div>
  );
}

export default Profile;