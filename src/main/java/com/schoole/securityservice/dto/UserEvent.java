package com.schoole.securityservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEvent {
    // Champs communs
    private Long userId;
    private String role;
    private String nom;
    private String prenom;
    private String email;

    // Champs spécifiques Etudiant
    private String matricule;
    private String niveau;
    private String dateNaissance;

    // Champs spécifiques Parent
    private String profession;
    private String phone;
    private Set<Long> enfantsIds;

    // Champs spécifiques Personnel
    private String poste;
}