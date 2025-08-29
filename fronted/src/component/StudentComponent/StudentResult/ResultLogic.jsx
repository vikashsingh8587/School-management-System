import { jwtDecode } from "jwt-decode";
import { useEffect, useState ,useContext} from "react";
import { StudentContext } from "../StudentDashboard"; 
import Result from "./Result";
function ResultLogic(params) {
    const userDataStudent = useContext(StudentContext);
     if (!userDataStudent) return <div>Loading...</div>;
     const loginUrl = `${import.meta.env.VITE_API_URL}/public/log-in`;


  

    return(<>
      <Result/>
    </>)
}
export default ResultLogic;