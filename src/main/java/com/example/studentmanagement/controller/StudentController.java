package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("students")
@Tag(name = "Students", description = "Gestion des etudiants du microservice")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "Enregistrer un etudiant", description = "Cree (ou met a jour si l'id existe) un etudiant")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Etudiant enregistre"),
            @ApiResponse(responseCode = "400", description = "Donnees invalides")
    })
    @PostMapping("/save")
    public ResponseEntity<Student> save(@Valid @RequestBody Student student) {
        Student saved = studentService.save(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @Operation(summary = "Modifier un etudiant existant")
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@Parameter(description = "Identifiant") @PathVariable int id,
                                          @Valid @RequestBody Student student) {
        Student existing = studentService.get(id);
        existing.setNom(student.getNom());
        existing.setPrenom(student.getPrenom());
        existing.setDateNaissance(student.getDateNaissance());
        return ResponseEntity.ok(studentService.save(existing));
    }

    @Operation(summary = "Supprimer un etudiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Etudiant supprime"),
            @ApiResponse(responseCode = "404", description = "Etudiant introuvable")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        return studentService.delete(id)
                ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Recuperer tous les etudiants")
    @GetMapping("/all")
    public ResponseEntity<List<Student>> findAll() {
        return new ResponseEntity<>(studentService.findAll(), HttpStatus.OK);
    }

    @Operation(summary = "Recuperer un etudiant par identifiant")
    @GetMapping("/{id}")
    public ResponseEntity<Student> findById(@PathVariable int id) {
        return ResponseEntity.ok(studentService.get(id));
    }

    @Operation(summary = "Compter les etudiants")
    @GetMapping("/count")
    public ResponseEntity<Long> countStudent() {
        return new ResponseEntity<>(studentService.countStudents(), HttpStatus.OK);
    }

    @Operation(summary = "Nombre d'etudiants par annee de naissance",
            description = "Retourne une collection de paires [annee, nombre]")
    @GetMapping("/byYear")
    public ResponseEntity<Collection<?>> findByYear() {
        return new ResponseEntity<>(studentService.findNbrStudentByYear(), HttpStatus.OK);
    }

    @Operation(summary = "Rechercher des etudiants par nom ou prenom")
    @GetMapping("/search")
    public ResponseEntity<Collection<Student>> search(@RequestParam String q) {
        return ResponseEntity.ok(studentService.search(q));
    }
}
