import { Link, Outlet, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";

function Student() {

  const { studentId } = useParams();

  return (
    <div>

      <Navbar />

      <h1>Student {studentId}</h1>

      {/* Tabs */}
      <div style={{marginBottom:"20px"}}>

        <Link to="profile">Profile</Link> |{" "}
        <Link to="courses">Courses</Link>

      </div>

      {/* Nested Page will render here */}
      <Outlet />

    </div>
  );
}

export default Student;