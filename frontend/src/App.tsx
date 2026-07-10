import { useEffect, useState } from "react";

import Header from "./components/Header";
import EventButtons from "./components/EventButtons";
import ShopperCard from "./components/ShopperCard";
import ConfidenceBar from "./components/ConfidenceBar";
import EvidenceCard from "./components/EvidenceCard";
import RecommendationCard from "./components/RecommendationCard";
import HistoryCard from "./components/HistoryCard";
import StatisticsCard from "./components/StatisticsCard";

import { getClassification } from "./services/api";
import type { ClassificationResponse } from "./types";

import "./App.css";

function App() {
  const [data, setData] = useState<ClassificationResponse | null>(null);

  // Used by buttons to refresh the dashboard
  const refreshData = async () => {
    try {
      const response = await getClassification();
      setData(response);
    } catch (error) {
      console.error("Failed to refresh data:", error);
    }
  };

  // Load initial data
  useEffect(() => {
    async function fetchData() {
      try {
        const response = await getClassification();
        setData(response);
      } catch (error) {
        console.error("Failed to load data:", error);
      }
    }

    fetchData();
  }, []);

  if (!data) {
    return <h2>Loading SmartCart AI...</h2>;
  }

  return (
    <div className="container">
      <Header />

      <EventButtons refresh={refreshData} />

      <ShopperCard state={data.state} />

      <ConfidenceBar confidence={data.confidence} />

      <EvidenceCard evidence={data.evidence} />

      <RecommendationCard recommendation={data.recommendation} />

      <HistoryCard history={data.history} />

      <StatisticsCard statistics={data.statistics} />
    </div>
  );
}

export default App;