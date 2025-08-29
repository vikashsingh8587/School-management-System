
import React from 'react';
import { AlertTriangle, ClipboardList, CalendarCheck, Library, GraduationCap } from 'lucide-react';


const notices = [
  {
    id: 1,
    type: 'urgent',
    icon: AlertTriangle,
    title: 'Urgent: Fee Payment Deadline',
    description: 'All outstanding fees must be paid by March 15, 2024, to avoid late penalties.',
    posted: 'March 1, 2024',
  },
  {
    id: 2,
    type: 'info',
    icon: ClipboardList,
    title: 'Course Registration Opens',
    description: 'Registration for Fall 2024 semester begins on March 20, 2024. Please consult with your advisor.',
    posted: 'February 28, 2024',
  },
  {
    id: 3,
    type: 'success',
    icon: CalendarCheck,
    title: 'Spring Break Schedule',
    description: 'Spring break will be from March 25-29, 2024. No classes will be held during this period.',
    posted: 'February 25, 2024',
  },
  {
    id: 4,
    type: 'warning',
    icon: Library,
    title: 'Library Hours Extended',
    description: 'The library will be open 24/7 during finals week (April 29 - May 3, 2024).',
    posted: 'February 20, 2024',
  },
  {
    id: 5,
    type: 'reminder',
    icon: GraduationCap,
    title: 'Graduation Application Reminder',
    description: 'Students planning to graduate in May 2024 must submit their graduation application by April 1, 2024.',
    posted: 'February 15, 2024',
  },
];

// Color variants for different notice types, mapping type to Tailwind CSS classes.
const noticeVariants = {
  urgent: {
    bg: 'bg-red-50',
    border: 'border-red-500',
    iconBg: 'bg-red-100',
    iconColor: 'text-red-600',
  },
  info: {
    bg: 'bg-blue-50',
    border: 'border-blue-500',
    iconBg: 'bg-blue-100',
    iconColor: 'text-blue-600',
  },
  success: {
    bg: 'bg-green-50',
    border: 'border-green-500',
    iconBg: 'bg-green-100',
    iconColor: 'text-green-600',
  },
  warning: {
    bg: 'bg-yellow-50',
    border: 'border-yellow-500',
    iconBg: 'bg-yellow-100',
    iconColor: 'text-yellow-600',
  },
  reminder: {
    bg: 'bg-purple-50',
    border: 'border-purple-500',
    iconBg: 'bg-purple-100',
    iconColor: 'text-purple-600',
  },
};
const NoticeItem = ({ icon: Icon, title, description, posted, type }) => {
  const variant = noticeVariants[type] || noticeVariants.info;

  return (
    <div className={`p-5 rounded-lg flex items-start space-x-4 border-l-4 ${variant.bg} ${variant.border}`}>
      <div className={`flex-shrink-0 w-10 h-10 rounded-lg flex items-center justify-center ${variant.iconBg}`}>
        <Icon className={`w-6 h-6 ${variant.iconColor}`} />
      </div>
      <div className="flex-grow">
        <h3 className="font-semibold text-gray-800">{title}</h3>
        <p className="mt-1 text-sm text-gray-600">{description}</p>
        <p className="mt-2 text-xs text-gray-400">Posted: {posted}</p>
      </div>
    </div>
  );
};
function Notice() {
    return(
       <div className="min-h-screen bg-gray-50 font-sans p-4 sm:p-6 md:p-8">
      <div className="max-w-4xl mx-auto">
        <header className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900">Notice Board</h1>
          <p className="mt-1 text-md text-gray-500">Important announcements and updates</p>
        </header>
        <main className="space-y-4">
          {notices.map((notice) => (
            <NoticeItem
              key={notice.id}
              icon={notice.icon}
              title={notice.title}
              description={notice.description}
              posted={notice.posted}
              type={notice.type}
            />
          ))}
        </main>
      </div>
    </div>
    )
}

export default Notice;