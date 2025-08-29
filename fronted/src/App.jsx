import { useState } from 'react'

import HomePage from './HomePage'
import SignUp from './Pages/SignUp'
import { BrowserRouter, Routes, Route } from 'react-router-dom';

import Fees from './component/StudentComponent/Fees'

import Notice from './component/StudentComponent/Notice'
import Marks from './component/StudentComponent/Marks'
import StudentDashboard from './component/StudentComponent/StudentDashboard'
import Overview from './component/StudentComponent/Overview'
import { ProfileCon ,ResultLogic} from '.';


function App() {


  return (
    <>
      <BrowserRouter>
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/signup" element={<SignUp />} />
          
          {/** student dashboard */}
          <Route path="/student-dashboard" element={<StudentDashboard />}>
          <Route index element={<Overview />} />

          {/* Child routes of student dashboard */}
          <Route path="profile" element={<ProfileCon/>} />
          <Route path="fees" element={<Fees />} />
          <Route path="marks" element={<Marks />} />
          <Route path="result" element={<ResultLogic />} />
          <Route path="notice" element={<Notice />} />
          
        </Route>


        </Routes>
      </BrowserRouter>



    </>
  )
}

export default App
