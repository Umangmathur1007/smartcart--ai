import "./EvidenceCard.css";

interface Props {
  evidence: string[];
}

export default function EvidenceCard({ evidence }: Props) {
  return (
    <div className="card">
      <h2 className="section-title">
        ✔ Classification Evidence
      </h2>

      <ul className="evidence-list">
        {evidence.map((item, index) => (
          <li key={index}>
            ✅ {item}
          </li>
        ))}
      </ul>
    </div>
  );
}