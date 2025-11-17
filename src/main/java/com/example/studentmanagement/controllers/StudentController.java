package com.example.studentmanagement.controllers;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.services.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("students")
@CrossOrigin(origins = "*") // Permet les requêtes depuis React (localhost:3000)
@Tag(name = "Students", description = "API de gestion des étudiants")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    @Operation(summary = "Ajouter un étudiant", description = "Crée un nouvel étudiant dans la base de données")
    public ResponseEntity<Student> save(@RequestBody Student student) {
        Student savedStudent = studentService.save(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un étudiant", description = "Supprime un étudiant par son identifiant")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        boolean deleted = studentService.delete(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/all")
    @Operation(summary = "Récupérer tous les étudiants", description = "Retourne la liste complète de tous les étudiants")
    public ResponseEntity<List<Student>> findAll() {
        List<Student> students = studentService.findAll();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @GetMapping("/count")
    @Operation(summary = "Compter les étudiants", description = "Retourne le nombre total d'étudiants")
    public ResponseEntity<Long> countStudent() {
        long count = studentService.countStudents();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    @GetMapping("/byYear")
    @Operation(summary = "Statistiques par année", description = "Retourne le nombre d'étudiants groupés par année de naissance")
    public ResponseEntity<List<Object[]>> findByYear() {
        Collection<?> studentsByYear = studentService.findNbrStudentByYear();
        // Convertir Collection<?> en List<Object[]> pour Swagger
        List<Object[]> result = new ArrayList<>();
        if (studentsByYear != null) {
            for (Object item : studentsByYear) {
                if (item instanceof Object[]) {
                    result.add((Object[]) item);
                }
            }
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}