package com.example.studentmanagement;

import com.example.studentmanagement.controllers.StudentController;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.services.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.boot.test.context.SpringBootTest;
import mon.projet1.studentmanagement.StudentManagementApplication;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doReturn;

@SpringBootTest(classes = StudentManagementApplication.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @Test
    void testSaveStudent() {
        Student student = new Student();
        student.setId(1);
        student.setNom("Mido");
        student.setPrenom("Ahmed");
        student.setDateNaissance(new Date());

        when(studentService.save(any(Student.class))).thenReturn(student);

        ResponseEntity<Student> response = studentController.save(student);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Mido", response.getBody().getNom());
    }

    @Test
    void testDeleteStudent() {
        when(studentService.delete(1)).thenReturn(true);

        ResponseEntity<Void> response = studentController.delete(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testDeleteStudentNotFound() {
        when(studentService.delete(999)).thenReturn(false);

        ResponseEntity<Void> response = studentController.delete(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void testFindAllStudents() {
        Student student1 = new Student();
        student1.setId(1);
        student1.setNom("LACHGAR");
        student1.setPrenom("Mohamed");

        Student student2 = new Student();
        student2.setId(2);
        student2.setNom("ALAMI");
        student2.setPrenom("Fatima");

        when(studentService.findAll()).thenReturn(Arrays.asList(student1, student2));

        ResponseEntity<List<Student>> response = studentController.findAll();

        assertEquals(2, response.getBody().size());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testCountStudents() {
        when(studentService.countStudents()).thenReturn(10L);

        ResponseEntity<Long> response = studentController.countStudent();

        assertEquals(10L, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testFindByYear() {
        // Simuler une réponse avec des données par année
        Object[] data1 = new Object[]{1985, 2L};
        Object[] data2 = new Object[]{1990, 1L};
        List<Object[]> mockData = Arrays.asList(data1, data2);
        
        // Utiliser doReturn pour éviter les problèmes de type générique
        doReturn(mockData).when(studentService).findNbrStudentByYear();

        ResponseEntity<List<Object[]>> response = studentController.findByYear();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }
}

