import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import StudentDashboard from './component/StudentComponent/StudentDashboard.jsx'
import { BrowserRouter } from 'react-router-dom'

createRoot(document.getElementById('root')).render(
  <StrictMode>
     <App /> 
    {/* <BrowserRouter>
    <StudentDashboard/>
    </BrowserRouter> */}
    
  </StrictMode>,
)
