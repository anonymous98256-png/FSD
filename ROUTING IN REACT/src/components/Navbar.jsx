import { Link } from "react-router-dom";

function Navbar() {
  return (
    <div style={{background:"#7ed1b2", padding:"10px"}}>

      <Link to="/">Home</Link> |{" "}
      <Link to="/student/1">Student 1</Link> |{" "}
      <Link to="/student/2">Student 2</Link> |{" "}
      <Link to="/student/3">Student 3</Link>

    </div>
  );
}

export default Navbar;