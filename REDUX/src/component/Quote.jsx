import { useDispatch, useSelector } from "react-redux";
import { fetchQuote } from "../redux/actions";

function Quote() {
  const dispatch = useDispatch();

  const { loading, quote, author, error } = useSelector((state) => state);

  return (
    <div style={{ padding: "20px" }}>
      <h2>Redux Thunk Demo</h2>

      <button onClick={() => dispatch(fetchQuote())}>
        Get Quote
      </button>

      {loading && <p>Loading...</p>}

      {quote && (
        <div>
          <p>quote: "{quote}"</p>
          <p>author: {author}</p>
        </div>
      )}

      {error && <p>{error}</p>}
    </div>
  );
}

export default Quote;