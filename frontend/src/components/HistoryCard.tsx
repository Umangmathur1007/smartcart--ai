import "./HistoryCard.css";

interface Props {
  history: string[];
}

const icons: Record<string, string> = {
  VIEW_PRODUCT: "👀",
  COMPARE_PRODUCT: "⚖",
  ADD_TO_CART: "🛒",
  USE_COUPON: "🎁",
  PURCHASE: "💳"
};

export default function HistoryCard({ history }: Props) {
  return (
    <div className="card">

      <h2 className="section-title">
        🕒 Event History
      </h2>

      <div className="timeline">

        {history.map((event, index) => (

          <div className="timeline-item" key={index}>

            <span className="timeline-icon">
              {icons[event] || "•"}
            </span>

            <span>{event.replaceAll("_"," ")}</span>

          </div>

        ))}

      </div>

    </div>
  );
}