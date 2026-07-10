import axios from "axios";
import type { ClassificationResponse } from "../types";
const API = "http://localhost:8080/api";

export const addEvent = async (eventType: string) => {
  await axios.post(`${API}/event`, {
    eventType,
  });
};

export const getClassification = async () => {
  const response = await axios.get<ClassificationResponse>(
    `${API}/classification`
  );

  return response.data;
};

export const resetSession = async () => {
  await axios.post(`${API}/reset`);
};