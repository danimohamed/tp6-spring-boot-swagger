package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findById(int id);

    /** Nombre d'etudiants par annee de naissance. */
    @Query("SELECT YEAR(s.dateNaissance), COUNT(s) FROM Student s GROUP BY YEAR(s.dateNaissance) ORDER BY YEAR(s.dateNaissance)")
    Collection<Object[]> findNbrStudentByYear();

    /** Recherche par nom (contient) ou prenom (contient), insensible a la casse. */
    @Query("SELECT s FROM Student s WHERE LOWER(s.nom) LIKE LOWER(:q) OR LOWER(s.prenom) LIKE LOWER(:q)")
    Collection<Student> search(@Param("q") String q);
}
