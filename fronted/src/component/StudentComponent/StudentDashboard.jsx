import { Link, NavLink } from "react-router-dom";
import Feature from "../Feature/Feature";
import { Outlet } from "react-router-dom";
import Header_dash from "../Feature/Header_dash";
import { createContext, useState, useEffect } from "react";
import {jwtDecode} from "jwt-decode"
export const StudentContext = createContext();

function StudentDashboard() {
    const [userData, setUserData] = useState(null);
    const [message, setMessage] = useState("");
    useEffect(() => {
        const fetchProfile = async () => {
            try {
                const token = localStorage.getItem("token");
                const decode = jwtDecode(token);
                const userId = decode.sub;

                const getProfileUrl = `${import.meta.env.VITE_API_URL}/api/students/${userId}`;
                const response = await fetch(getProfileUrl, {
                    headers: {
                        'Authorization': `Bearer ${token}`
                    }
                });
                const result = await response.json();
                console.log(result);
                

                if (result != null) {
                    setUserData(result);
                }
            } catch (error) {
                if (error.response) {
                    setMessage(`Error: ${error.response.data}`);
                } else {
                    setMessage("Login failed. Please try again later.");
                }
                console.error("Login failed:", error);
            }
        }

        fetchProfile();
    }, []);


console.log(userData);






    const getNavLinkClass = ({ isActive }) => {
        return `cursor-pointer py-2 text-shadow-amber-100 rounded-b-sm transition-all duration-300 w-23
                hover:bg-gray-100 hover:text-shadow-gray-800
                ${isActive ? "bg-gray-50 text-black rounded-xl px-2" : "bg-gray-200 text-black"}`;
    };

    return (
          <StudentContext.Provider value={userData}>
        <div className="min-h-screen bg-background">
            <div className="container mx-auto p-6">

                <Header_dash title={"Student Dashboard"} name={"vikash"} />
                <div className="flex w-full  ">
                    <nav className="w-full bg-gray-200 px-4 rounded-lg flex  items-center justify-between g-4">
                        <NavLink to="/student-dashboard" end className={getNavLinkClass}>Overview</NavLink>
                        <NavLink to="/student-dashboard/profile" className={getNavLinkClass}>Profile</NavLink>
                        <NavLink to="/student-dashboard/fees" className={getNavLinkClass}> Fees </NavLink>
                        <NavLink to="/student-dashboard/marks" className={getNavLinkClass}>  Mark </NavLink>
                        <NavLink to="/student-dashboard/result" className={getNavLinkClass}>Result</NavLink>
                        <NavLink to="/student-dashboard/notice" className={getNavLinkClass}>  Notice</NavLink>
                    </nav>
                </div>
                <div>
                    <main className="flex-1 p-4 bg-gray-100">
                        <Outlet />   {/* <- yaha nested routes ka content dikhega */}
                    </main>


                </div>


            </div>
        </div>

</StudentContext.Provider>
    );
}
export default StudentDashboard;