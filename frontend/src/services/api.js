import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/students';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const studentService = {
  // Récupérer tous les étudiants
  getAllStudents: async () => {
    const response = await api.get('/all');
    return response.data;
  },

  // Ajouter un étudiant
  saveStudent: async (student) => {
    const response = await api.post('/save', student);
    return response.data;
  },

  // Supprimer un étudiant
  deleteStudent: async (id) => {
    const response = await api.delete(`/delete/${id}`);
    return response;
  },

  // Compter les étudiants
  countStudents: async () => {
    const response = await api.get('/count');
    return response.data;
  },

  // Obtenir les statistiques par année
  getStudentsByYear: async () => {
    const response = await api.get('/byYear');
    return response.data;
  },
};

export default studentService;



