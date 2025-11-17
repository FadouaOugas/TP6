import React, { useState, useEffect } from 'react';
import './App.css';
import StudentList from './components/StudentList';
import StudentForm from './components/StudentForm';
import Statistics from './components/Statistics';
import studentService from './services/api';

function App() {
  const [students, setStudents] = useState([]);
  const [totalCount, setTotalCount] = useState(0);
  const [studentsByYear, setStudentsByYear] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [refreshKey, setRefreshKey] = useState(0);

  // Charger les données au démarrage
  useEffect(() => {
    loadAllData();
  }, [refreshKey]);

  const loadAllData = async () => {
    setLoading(true);
    setError(null);
    try {
      const [studentsData, count, byYear] = await Promise.all([
        studentService.getAllStudents(),
        studentService.countStudents(),
        studentService.getStudentsByYear(),
      ]);
      setStudents(studentsData);
      setTotalCount(count);
      setStudentsByYear(byYear);
    } catch (err) {
      setError('Erreur lors du chargement des données. Vérifiez que le serveur Spring Boot est démarré.');
      console.error('Erreur:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleAddStudent = async (student) => {
    setLoading(true);
    setError(null);
    try {
      await studentService.saveStudent(student);
      setRefreshKey(prev => prev + 1); // Rafraîchir les données
    } catch (err) {
      setError('Erreur lors de l\'ajout de l\'étudiant.');
      console.error('Erreur:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteStudent = async (id) => {
    setLoading(true);
    setError(null);
    try {
      await studentService.deleteStudent(id);
      setRefreshKey(prev => prev + 1); // Rafraîchir les données
    } catch (err) {
      setError('Erreur lors de la suppression de l\'étudiant.');
      console.error('Erreur:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>📚 Gestion des Étudiants</h1>
        <p className="subtitle">Application Spring Boot + React</p>
      </header>

      <main className="App-main">
        {error && (
          <div className="error-message">
            <span>⚠️</span> {error}
          </div>
        )}

        <div className="container">
          <div className="left-panel">
            <StudentForm onAddStudent={handleAddStudent} loading={loading} />
            
            <Statistics 
              totalCount={totalCount}
              studentsByYear={studentsByYear}
              loading={loading}
            />
          </div>

          <div className="right-panel">
            <StudentList 
              students={students}
              onDeleteStudent={handleDeleteStudent}
              loading={loading}
            />
          </div>
        </div>
      </main>

      <footer className="App-footer">
        <p>Testez toutes les fonctionnalités de l'API REST Spring Boot</p>
      </footer>
    </div>
  );
}

export default App;



