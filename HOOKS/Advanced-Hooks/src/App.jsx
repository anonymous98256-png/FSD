import { createContext, useCallback, useContext, useEffect, useMemo, useReducer, useRef } from "react";
import axios from "axios";

const AppContext = createContext();

const initialState = {
  posts: [],
  loading: false,
  error: null,
  apiCalls: 0,
};

function reducer(state, action) {
  switch (action.type) {
    case "FETCH_START":
      return { ...state, loading: true, error: null };

    case "FETCH_SUCCESS":
      return {
        ...state,
        loading: false,
        posts: action.payload,
        apiCalls: state.apiCalls + 1,
      };

    case "FETCH_ERROR":
      return { ...state, loading: false, error: action.payload };

    case "CLEAR":
      return { ...state, posts: [], error: null };

    default:
      throw new Error("Unknown action type");
  }
}

function AppProvider({ children }) {
  const [state, dispatch] = useReducer(reducer, initialState);

  const value = useMemo(() => ({ state, dispatch }), [state]);

  return <AppContext.Provider value={value}>{children}</AppContext.Provider>;
}

function useAppContext() {
  return useContext(AppContext);
}

function Posts() {
  const { state, dispatch } = useAppContext();
  const inputRef = useRef(null);

  useEffect(() => {
    inputRef.current.focus();
  }, []);

  // stable callback
  const fetchPosts = useCallback(async () => {
    const userId = Number(inputRef.current.value);

    dispatch({ type: "CLEAR" });

    if (!userId || userId < 1 || userId > 10) {
      dispatch({ type: "FETCH_ERROR", payload: "User ID must be 1–10" });
      return;
    }

    dispatch({ type: "FETCH_START" });

    try {
      const res = await axios.get(
        `https://jsonplaceholder.typicode.com/posts?userId=${userId}`
      );
      dispatch({ type: "FETCH_SUCCESS", payload: res.data });
    } catch {
      dispatch({ type: "FETCH_ERROR", payload: "API request failed" });
    }
  }, [dispatch]);

  // expensive derived value
  const totalTitleLength = useMemo(() => {
    console.log("Expensive calculation running...");
    return state.posts.reduce((sum, p) => sum + p.title.length, 0);
  }, [state.posts]);

  return (
    <div style={{ padding: "20px" }}>
      <h1>Advanced React Hooks</h1>

      <input
        ref={inputRef}
        type="number"
        placeholder="User ID (1-10)"
        style={{ marginRight: "10px", padding: "6px" }}
      />

      <button onClick={fetchPosts}>Fetch Posts</button>

      <p>API Calls: {state.apiCalls}</p>

      {state.loading && <p>Loading...</p>}
      {state.error && <p style={{ color: "red" }}>{state.error}</p>}

      <p>
        Total title characters (useMemo):{" "}
        <strong>{totalTitleLength}</strong>
      </p>

      <ul>
        {state.posts.map((post) => (
          <li key={post.id}>{post.title}</li>
        ))}
      </ul>
    </div>
  );
}

export default function App() {
  return (
    <AppProvider>
      <Posts />
    </AppProvider>
  );
}