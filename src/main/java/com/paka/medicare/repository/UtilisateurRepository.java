package com.paka.medicare.repository;

import com.paka.medicare.domain.entity.Utilisateur;
import com.paka.medicare.domain.enumeration.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);

    Optional<Utilisateur> findByMatricule(String matricule);

    List<Utilisateur> findByRole(Role role);

    List<Utilisateur> findByDepartementId(Long departementId);

    List<Utilisateur> findByRoleAndDepartementId(Role role, Long departementId);
}
