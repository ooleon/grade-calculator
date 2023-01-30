// Types for Grade entity
export interface Grade {
  id?: string;
  studentId: string;
  studentName: string;
  subject: string;
  score: number;
  weight?: number;
  category?: string;
  createdAt?: string;
  updatedAt?: string;
  isPassing?: boolean;
  weightedScore?: number;
}

export interface GradeRequest {
  studentId: string;
  studentName: string;
  subject: string;
  score: number;
  weight?: number;
  category?: string;
}

export interface AverageResponse {
  studentId: string;
  simpleAverage: number;
  weightedAverage: number;
  totalGrades: number;
  letterGrade: string;
  isPassing: boolean;
}

export interface ErrorResponse {
  timestamp: string;
  status: number;
  error: string;
  message: string;
  validationErrors?: Record<string, string>;
}
