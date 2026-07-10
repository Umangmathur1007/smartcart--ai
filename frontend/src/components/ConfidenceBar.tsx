import "./ConfidenceBar.css";

interface Props {
  confidence: number;
}

export default function ConfidenceBar({ confidence }: Props) {
  return (
    <div className="card">
      <h2 className="section-title">Confidence Score</h2>

      <div className="progress-container">
        <div
          className="progress-bar"
          style={{ width: `${confidence}%` }}
        >
          {confidence}%
        </div>
      </div>
    </div>
  );
}