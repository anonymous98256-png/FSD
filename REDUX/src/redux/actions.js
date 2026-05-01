export const fetchQuote = () => {
  return async (dispatch) => {
    dispatch({ type: "FETCH_QUOTE_REQUEST" });

    try {
      const res = await fetch("https://dummyjson.com/quotes/1");
      const data = await res.json();

      dispatch({
        type: "FETCH_QUOTE_SUCCESS",
        payload: data,
      });
    } catch (error) {
      dispatch({
        type: "FETCH_QUOTE_FAILURE",
        payload: "Failed to fetch quote",
      });
    }
  };
};