import { Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import Student from "./pages/Student";
import StudentProfile from "./pages/StudentProfile";
import StudentCourses from "./pages/StudentCourses";

function App() {
  return (
    <Routes>

      <Route path="/" element={<Home />} />

      {/* Parent Route */}
      <Route path="/student/:studentId" element={<Student />}>

        {/* Nested Routes */}
        <Route path="profile" element={<StudentProfile />} />
        <Route path="courses" element={<StudentCourses />} />

      </Route>

    </Routes>
  );
}

export default App;