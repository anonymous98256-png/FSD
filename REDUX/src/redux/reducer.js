const initialState = {
  loading: false,
  quote: "",
  author: "",
  error: "",
};

const quoteReducer = (state = initialState, action) => {
  switch (action.type) {
    case "FETCH_QUOTE_REQUEST":
      return {
        ...state,
        loading: true,
      };

    case "FETCH_QUOTE_SUCCESS":
      return {
        loading: false,
        quote: action.payload.quote,
        author: action.payload.author,
        error: "",
      };

    case "FETCH_QUOTE_FAILURE":
      return {
        loading: false,
        quote: "",
        author: "",
        error: action.payload,
      };

    default:
      return state;
  }
};

export default quoteReducer;