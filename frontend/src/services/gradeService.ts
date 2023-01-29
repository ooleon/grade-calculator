import axios, { AxiosInstance } from 'axios';
import { Grade, GradeRequest, AverageResponse } from '../types/Grade';

// API Configuration
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

// Axios instance with default configuration
const apiClient: AxiosInstance = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 10000,
});

// Grade API Service
export const gradeService = {
  // Create a new grade
  createGrade: async (grade: GradeRequest): Promise<Grade> => {
    const response = await apiClient.post<Grade>('/grades', grade);
    return response.data;
  },

  // Get all grades
  getAllGrades: async (): Promise<Grade[]> => {
    const response = await apiClient.get<Grade[]>('/grades');
    return response.data;
  },

  // Get grade by ID
  getGradeById: async (id: string): Promise<Grade> => {
    const response = await apiClient.get<Grade>(`/grades/${id}`);
    return response.data;
  },

  // Update grade
  updateGrade: async (id: string, grade: GradeRequest): Promise<Grade> => {
    const response = await apiClient.put<Grade>(`/grades/${id}`, grade);
    return response.data;
  },

  // Delete grade
  deleteGrade: async (id: string): Promise<void> => {
    await apiClient.delete(`/grades/${id}`);
  },

  // Get grades by student ID
  getGradesByStudent: async (studentId: string): Promise<Grade[]> => {
    const response = await apiClient.get<Grade[]>(`/grades/student/${studentId}`);
    return response.data;
  },

  // Get grades by subject
  getGradesBySubject: async (subject: string): Promise<Grade[]> => {
    const response = await apiClient.get<Grade[]>(`/grades/subject/${subject}`);
    return response.data;
  },

  // Calculate student average
  calculateAverage: async (studentId: string): Promise<AverageResponse> => {
    const response = await apiClient.get<AverageResponse>(`/grades/calculate/${studentId}`);
    return response.data;
  },
};

export default apiClient;
