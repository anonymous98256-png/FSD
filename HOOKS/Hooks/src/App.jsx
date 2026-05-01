import { useEffect, useRef, useState } from "react";
import axios from "axios";
import "./App.css";

function App() {
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const inputRef = useRef(null);
  const apiCallCount = useRef(0);

  useEffect(() => {
    inputRef.current.focus();
  }, []);

  const fetchPosts = async () => {
    const userId = Number(inputRef.current.value);

    // reset previous state
    setPosts([]);
    setError(null);

    // validation
    if (!userId) {
      setError("User ID is required");
      return;
    }

    if (userId < 1 || userId > 10) {
      setError("Enter a valid User ID (1 to 10)");
      return;
    }

    setLoading(true);
    apiCallCount.current += 1;

    try {
      const res = await axios.get(
        `https://jsonplaceholder.typicode.com/posts?userId=${userId}`
      );
      setPosts(res.data);
    } catch (err) {
      setError("Failed to fetch posts");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>Axios + useRef + useEffect</h1>

      <input
        ref={inputRef}
        type="number"
        placeholder="Enter userId (1-10)"
        style={{ padding: "8px", marginRight: "10px" }}
      />

      <button onClick={fetchPosts}>Fetch Posts</button>

      <p>
        API calls made: <strong>{apiCallCount.current}</strong>
      </p>

      {loading && <p>Loading...</p>}
      {error && <p style={{ color: "red" }}>{error}</p>}

      <ul>
        {posts.map((post) => (
          <li key={post.id}>{post.title}</li>
        ))}
      </ul>
    </div>
  );
}

export default App;