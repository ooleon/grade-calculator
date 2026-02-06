import React, { useState, useEffect } from 'react';
import GradeForm from './components/GradeForm';
import GradeList from './components/GradeList';
import AverageCalculator from './components/AverageCalculator';
import { gradeService } from './services/gradeService';
import { Grade, GradeRequest } from './types/Grade';
import './App.css';

function App() {
  const [grades, setGrades] = useState<Grade[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [successMessage, setSuccessMessage] = useState<string | null>(null);
  const [editingGrade, setEditingGrade] = useState<Grade | null>(null);
  const [filterStudentId, setFilterStudentId] = useState('');

  // Load all grades on mount
  useEffect(() => {
    loadGrades();
  }, []);

  const loadGrades = async () => {
    try {
      setLoading(true);
      const data = await gradeService.getAllGrades();
      setGrades(data);
      setError(null);
    } catch (err: any) {
      setError('Failed to load grades: ' + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const handleCreateGrade = async (gradeRequest: GradeRequest) => {
    try {
      if (editingGrade) {
        // Update existing grade
        const updated = await gradeService.updateGrade(editingGrade.id!, gradeRequest);
        setGrades(grades.map(g => g.id === updated.id ? updated : g));
        setSuccessMessage('Grade updated successfully!');
        setEditingGrade(null);
      } else {
        // Create new grade
        const created = await gradeService.createGrade(gradeRequest);
        setGrades([...grades, created]);
        setSuccessMessage('Grade added successfully!');
      }
      setError(null);
      setTimeout(() => setSuccessMessage(null), 3000);
    } catch (err: any) {
      setError('Failed to save grade: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleDeleteGrade = async (id: string) => {
    if (!window.confirm('Are you sure you want to delete this grade?')) {
      return;
    }

    try {
      await gradeService.deleteGrade(id);
      setGrades(grades.filter(g => g.id !== id));
      setSuccessMessage('Grade deleted successfully!');
      setError(null);
      setTimeout(() => setSuccessMessage(null), 3000);
    } catch (err: any) {
      setError('Failed to delete grade: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEditGrade = (grade: Grade) => {
    setEditingGrade(grade);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleCancelEdit = () => {
    setEditingGrade(null);
  };

  const handleFilterChange = (studentId: string) => {
    setFilterStudentId(studentId);
  };

  const filteredGrades = filterStudentId
    ? grades.filter(g => g.studentId.toLowerCase().includes(filterStudentId.toLowerCase()))
    : grades;

  return (
    <div className="App">
      <header className="app-header">
        <h1>📊 Grade Calculator</h1>
        <p>Manage and calculate student grades with ease</p>
      </header>

      <main className="app-main">
        {/* Messages */}
        {error && (
          <div className="alert alert-error">
            <span>❌</span> {error}
          </div>
        )}
        {successMessage && (
          <div className="alert alert-success">
            <span>✓</span> {successMessage}
          </div>
        )}

        {/* Grade Form Section */}
        <section className="section">
          <div className="section-header">
            <h2>{editingGrade ? 'Edit Grade' : 'Add New Grade'}</h2>
            {editingGrade && (
              <button onClick={handleCancelEdit} className="btn btn-secondary">
                Cancel Edit
              </button>
            )}
          </div>
          <GradeForm
            onSubmit={handleCreateGrade}
            initialData={editingGrade ? {
              studentId: editingGrade.studentId,
              studentName: editingGrade.studentName,
              subject: editingGrade.subject,
              score: editingGrade.score,
              weight: editingGrade.weight,
              category: editingGrade.category,
            } : undefined}
            isEditing={!!editingGrade}
          />
        </section>

        {/* Average Calculator Section */}
        <section className="section">
          <AverageCalculator />
        </section>

        {/* Grades List Section */}
        <section className="section">
          <div className="section-header">
            <h2>All Grades ({filteredGrades.length})</h2>
            <div className="filter-controls">
              <input
                type="text"
                placeholder="Filter by Student ID"
                value={filterStudentId}
                onChange={(e) => handleFilterChange(e.target.value)}
                className="filter-input"
              />
              {filterStudentId && (
                <button 
                  onClick={() => setFilterStudentId('')}
                  className="btn btn-sm btn-clear"
                >
                  Clear
                </button>
              )}
            </div>
          </div>

          {loading ? (
            <div className="loading">Loading grades...</div>
          ) : (
            <GradeList
              grades={filteredGrades}
              onDelete={handleDeleteGrade}
              onEdit={handleEditGrade}
            />
          )}
        </section>
      </main>

      <footer className="app-footer">
        <p>Grade Calculator App • Built with Spring Boot & React</p>
      </footer>
    </div>
  );
}

export default App;
