import { useParams } from "react-router-dom";

function StudentCourses() {

  const { studentId } = useParams();

  const courses = {
    1: ["React", "JavaScript", "NodeJS"],
    2: ["Python", "Django", "Machine Learning"],
    3: ["Java", "Spring Boot", "Microservices"]
  };

  return (
    <div>

      <h2>Courses of Student {studentId}</h2>

      <ul>
        {courses[studentId]?.map((course, index) => (
          <li key={index}>{course}</li>
        ))}
      </ul>

    </div>
  );
}

export default StudentCourses;