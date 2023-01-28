import React, { useState } from 'react';
import { GradeRequest } from '../types/Grade';

interface GradeFormProps {
  onSubmit: (grade: GradeRequest) => void;
  initialData?: GradeRequest;
  isEditing?: boolean;
}

const GradeForm: React.FC<GradeFormProps> = ({ onSubmit, initialData, isEditing = false }) => {
  const [formData, setFormData] = useState<GradeRequest>(
    initialData || {
      studentId: '',
      studentName: '',
      subject: '',
      score: 0,
      weight: 100,
      category: 'Exam',
    }
  );

  const [errors, setErrors] = useState<Record<string, string>>({});

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: name === 'score' || name === 'weight' ? parseFloat(value) || 0 : value,
    }));
    // Clear error when user starts typing
    if (errors[name]) {
      setErrors((prev) => ({ ...prev, [name]: '' }));
    }
  };

  const validate = (): boolean => {
    const newErrors: Record<string, string> = {};

    if (!formData.studentId.trim()) {
      newErrors.studentId = 'Student ID is required';
    }
    if (!formData.studentName.trim()) {
      newErrors.studentName = 'Student name is required';
    }
    if (!formData.subject.trim()) {
      newErrors.subject = 'Subject is required';
    }
    if (formData.score < 0 || formData.score > 100) {
      newErrors.score = 'Score must be between 0 and 100';
    }
    if (formData.weight && (formData.weight < 0 || formData.weight > 100)) {
      newErrors.weight = 'Weight must be between 0 and 100';
    }

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (validate()) {
      onSubmit(formData);
      if (!isEditing) {
        // Reset form after submission
        setFormData({
          studentId: '',
          studentName: '',
          subject: '',
          score: 0,
          weight: 100,
          category: 'Exam',
        });
      }
    }
  };

  return (
    <form onSubmit={handleSubmit} className="grade-form">
      <div className="form-group">
        <label htmlFor="studentId">Student ID *</label>
        <input
          type="text"
          id="studentId"
          name="studentId"
          value={formData.studentId}
          onChange={handleChange}
          className={errors.studentId ? 'error' : ''}
        />
        {errors.studentId && <span className="error-message">{errors.studentId}</span>}
      </div>

      <div className="form-group">
        <label htmlFor="studentName">Student Name *</label>
        <input
          type="text"
          id="studentName"
          name="studentName"
          value={formData.studentName}
          onChange={handleChange}
          className={errors.studentName ? 'error' : ''}
        />
        {errors.studentName && <span className="error-message">{errors.studentName}</span>}
      </div>

      <div className="form-group">
        <label htmlFor="subject">Subject *</label>
        <input
          type="text"
          id="subject"
          name="subject"
          value={formData.subject}
          onChange={handleChange}
          className={errors.subject ? 'error' : ''}
        />
        {errors.subject && <span className="error-message">{errors.subject}</span>}
      </div>

      <div className="form-group">
        <label htmlFor="score">Score (0-100) *</label>
        <input
          type="number"
          id="score"
          name="score"
          min="0"
          max="100"
          step="0.1"
          value={formData.score}
          onChange={handleChange}
          className={errors.score ? 'error' : ''}
        />
        {errors.score && <span className="error-message">{errors.score}</span>}
      </div>

      <div className="form-group">
        <label htmlFor="weight">Weight (%)</label>
        <input
          type="number"
          id="weight"
          name="weight"
          min="0"
          max="100"
          step="1"
          value={formData.weight}
          onChange={handleChange}
          className={errors.weight ? 'error' : ''}
        />
        {errors.weight && <span className="error-message">{errors.weight}</span>}
      </div>

      <div className="form-group">
        <label htmlFor="category">Category</label>
        <select
          id="category"
          name="category"
          value={formData.category}
          onChange={handleChange}
        >
          <option value="Exam">Exam</option>
          <option value="Quiz">Quiz</option>
          <option value="Homework">Homework</option>
          <option value="Project">Project</option>
          <option value="Participation">Participation</option>
          <option value="Other">Other</option>
        </select>
      </div>

      <button type="submit" className="btn btn-primary">
        {isEditing ? 'Update Grade' : 'Add Grade'}
      </button>
    </form>
  );
};

export default GradeForm;
