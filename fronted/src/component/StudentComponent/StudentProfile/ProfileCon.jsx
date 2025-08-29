// ProfileCon.js
import { useContext } from "react";
import Profile from "./Profile";
import { StudentContext } from "../StudentDashboard"; 

function ProfileCon() {
  const userData = useContext(StudentContext);
  console.log(userData);
  

  if (!userData) return <div>Loading...</div>;

  return <Profile studentData={userData} />;
}

export default ProfileCon;
