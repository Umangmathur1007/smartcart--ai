import type { Statistics } from "../types";
import "./StatisticsCard.css";

interface Props {
  statistics: Statistics;
}

export default function StatisticsCard({ statistics }: Props) {
  const cards = [
    { title: "👀 Views", value: statistics.views, color: "#3b82f6" },
    { title: "⚖ Comparisons", value: statistics.comparisons, color: "#8b5cf6" },
    { title: "🛒 Cart Adds", value: statistics.cartAdds, color: "#10b981" },
    { title: "🎁 Coupons", value: statistics.coupons, color: "#f59e0b" },
    { title: "💳 Purchases", value: statistics.purchases, color: "#ef4444" },
    { title: "📊 Total Events", value: statistics.totalEvents, color: "#14b8a6" }
  ];

  return (
    <div className="card">
      <h2 className="section-title">Session Statistics</h2>

      <div className="stats-grid">
        {cards.map((card) => (
          <div
            key={card.title}
            className="stat-card"
            style={{ borderTop: `6px solid ${card.color}` }}
          >
            <h3>{card.title}</h3>
            <h1>{card.value}</h1>
          </div>
        ))}
      </div>
    </div>
  );
}