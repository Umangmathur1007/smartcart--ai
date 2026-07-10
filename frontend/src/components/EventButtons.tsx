import "./EventButtons.css";
import { addEvent, resetSession } from "../services/api";

interface Props {
  refresh: () => void;
}

export default function EventButtons({ refresh }: Props) {
  const handleClick = async (event: string) => {
    await addEvent(event);
    refresh();
  };

  const handleReset = async () => {
    await resetSession();
    refresh();
  };

  return (
    <div className="button-container">
      <button onClick={() => handleClick("VIEW_PRODUCT")}>👀 View</button>

      <button onClick={() => handleClick("COMPARE_PRODUCT")}>
        ⚖ Compare
      </button>

      <button onClick={() => handleClick("ADD_TO_CART")}>
        🛒 Cart
      </button>

      <button onClick={() => handleClick("USE_COUPON")}>
        🎁 Coupon
      </button>

      <button onClick={() => handleClick("PURCHASE")}>
        💳 Purchase
      </button>

      <button className="reset-btn" onClick={handleReset}>
        🔄 Reset
      </button>
    </div>
  );
}