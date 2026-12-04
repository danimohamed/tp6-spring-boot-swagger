package com.example.studentmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

@Entity
@Table(name = "student")
@Schema(description = "Etudiant de la plateforme")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant auto-genere", example = "1")
    private int id;

    @NotBlank(message = "Le nom est obligatoire")
    @Schema(description = "Nom de famille", example = "LACHGAR")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    @Schema(description = "Prenom", example = "Mohamed")
    private String prenom;

    @Temporal(TemporalType.DATE)
    @Past(message = "La date de naissance doit etre dans le passe")
    @Schema(description = "Date de naissance (yyyy-MM-dd)", example = "1985-09-01")
    private Date dateNaissance;

    public Student() {
    }

    public Student(String nom, String prenom, Date dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
}
