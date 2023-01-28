import React from 'react';
import { Grade } from '../types/Grade';

interface GradeListProps {
  grades: Grade[];
  onDelete: (id: string) => void;
  onEdit?: (grade: Grade) => void;
}

const GradeList: React.FC<GradeListProps> = ({ grades, onDelete, onEdit }) => {
  const getLetterGrade = (score: number): string => {
    if (score >= 90) return 'A';
    if (score >= 80) return 'B';
    if (score >= 70) return 'C';
    if (score >= 60) return 'D';
    return 'F';
  };

  const getGradeClass = (score: number): string => {
    if (score >= 90) return 'grade-a';
    if (score >= 80) return 'grade-b';
    if (score >= 70) return 'grade-c';
    if (score >= 60) return 'grade-d';
    return 'grade-f';
  };

  if (grades.length === 0) {
    return (
      <div className="no-grades">
        <p>No grades found. Add your first grade above!</p>
      </div>
    );
  }

  return (
    <div className="grade-list">
      <table className="grade-table">
        <thead>
          <tr>
            <th>Student ID</th>
            <th>Student Name</th>
            <th>Subject</th>
            <th>Category</th>
            <th>Score</th>
            <th>Weight</th>
            <th>Letter</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {grades.map((grade) => (
            <tr key={grade.id}>
              <td>{grade.studentId}</td>
              <td>{grade.studentName}</td>
              <td>{grade.subject}</td>
              <td>
                <span className={`category-badge ${grade.category?.toLowerCase()}`}>
                  {grade.category || 'N/A'}
                </span>
              </td>
              <td>
                <span className={`score ${getGradeClass(grade.score)}`}>
                  {grade.score.toFixed(1)}
                </span>
              </td>
              <td>{grade.weight ? `${grade.weight}%` : 'N/A'}</td>
              <td>
                <span className={`letter-grade ${getGradeClass(grade.score)}`}>
                  {getLetterGrade(grade.score)}
                </span>
              </td>
              <td>
                <span className={`status ${grade.isPassing ? 'passing' : 'failing'}`}>
                  {grade.isPassing ? '✓ Pass' : '✗ Fail'}
                </span>
              </td>
              <td className="actions">
                {onEdit && (
                  <button
                    onClick={() => onEdit(grade)}
                    className="btn btn-sm btn-edit"
                    title="Edit"
                  >
                    ✎
                  </button>
                )}
                <button
                  onClick={() => grade.id && onDelete(grade.id)}
                  className="btn btn-sm btn-delete"
                  title="Delete"
                >
                  🗑
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default GradeList;
