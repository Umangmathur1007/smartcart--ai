import axios from "axios";
import type { ClassificationResponse } from "../types";

const API_URL = "https://smartcart-ai-production-973a.up.railway.app/api";

export const addEvent = async (eventType: string) => {
  const response = await axios.post<ClassificationResponse>(
    `${API_URL}/event`,
    { eventType }
  );

  return response.data;
};

export const getClassification = async () => {
  const response = await axios.get<ClassificationResponse>(
    `${API_URL}/classification`
  );

  return response.data;
};

export const resetSession = async () => {
  await axios.post(`${API_URL}/reset`);
};