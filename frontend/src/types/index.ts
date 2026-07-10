export interface Statistics {
  views: number;
  comparisons: number;
  cartAdds: number;
  coupons: number;
  purchases: number;
  totalEvents: number;
}

export interface ClassificationResponse {
  state: string;
  confidence: number;
  evidence: string[];
  recommendation: string;
  history: string[];
  statistics: Statistics;
}