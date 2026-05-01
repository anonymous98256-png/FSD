import { useParams } from "react-router-dom";

function StudentProfile() {

  const { studentId } = useParams();

  const students = {
    1: { name: "Rahul", age: 20 },
    2: { name: "Amit", age: 21 },
    3: { name: "Priya", age: 22 }
  };

  const student = students[studentId];

  return (
    <div>

      <h2>Student Profile</h2>

      <p>Name: {student?.name}</p>
      <p>Age: {student?.age}</p>

    </div>
  );
}

export default StudentProfile;