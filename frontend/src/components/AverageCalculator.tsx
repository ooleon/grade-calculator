import React, { useState } from 'react';
import { AverageResponse } from '../types/Grade';
import { gradeService } from '../services/gradeService';

const AverageCalculator: React.FC = () => {
  const [studentId, setStudentId] = useState('');
  const [average, setAverage] = useState<AverageResponse | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleCalculate = async () => {
    if (!studentId.trim()) {
      setError('Please enter a Student ID');
      return;
    }

    setLoading(true);
    setError('');
    
    try {
      const result = await gradeService.calculateAverage(studentId);
      setAverage(result);
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to calculate average');
      setAverage(null);
    } finally {
      setLoading(false);
    }
  };

  const getLetterGradeClass = (grade: string): string => {
    switch (grade) {
      case 'A': return 'grade-a';
      case 'B': return 'grade-b';
      case 'C': return 'grade-c';
      case 'D': return 'grade-d';
      default: return 'grade-f';
    }
  };

  return (
    <div className="average-calculator">
      <h3>Calculate Student Average</h3>
      
      <div className="calculator-input">
        <input
          type="text"
          placeholder="Enter Student ID"
          value={studentId}
          onChange={(e) => {
            setStudentId(e.target.value);
            setError('');
          }}
          onKeyPress={(e) => e.key === 'Enter' && handleCalculate()}
        />
        <button 
          onClick={handleCalculate} 
          disabled={loading}
          className="btn btn-primary"
        >
          {loading ? 'Calculating...' : 'Calculate'}
        </button>
      </div>

      {error && <div className="error-message">{error}</div>}

      {average && (
        <div className="average-result">
          <div className="result-header">
            <h4>Results for Student: {average.studentId}</h4>
            <span className={`status-badge ${average.isPassing ? 'passing' : 'failing'}`}>
              {average.isPassing ? '✓ PASSING' : '✗ FAILING'}
            </span>
          </div>

          <div className="metrics-grid">
            <div className="metric-card">
              <div className="metric-label">Simple Average</div>
              <div className="metric-value">
                {average.simpleAverage.toFixed(2)}%
              </div>
            </div>

            <div className="metric-card">
              <div className="metric-label">Weighted Average</div>
              <div className="metric-value">
                {average.weightedAverage.toFixed(2)}%
              </div>
            </div>

            <div className="metric-card">
              <div className="metric-label">Letter Grade</div>
              <div className={`metric-value letter ${getLetterGradeClass(average.letterGrade)}`}>
                {average.letterGrade}
              </div>
            </div>

            <div className="metric-card">
              <div className="metric-label">Total Grades</div>
              <div className="metric-value">
                {average.totalGrades}
              </div>
            </div>
          </div>

          <div className="grade-info">
            <p>
              {average.isPassing 
                ? '🎉 Great job! This student is meeting the passing criteria.'
                : '⚠️ This student needs improvement to reach the passing threshold (60%).'}
            </p>
          </div>
        </div>
      )}
    </div>
  );
};

export default AverageCalculator;
