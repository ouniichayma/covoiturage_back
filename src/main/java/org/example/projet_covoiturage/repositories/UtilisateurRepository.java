package org.example.projet_covoiturage.repositories;

import jakarta.persistence.Tuple;
import org.example.projet_covoiturage.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findUserById(Long id);

    // Modify the query to select specific fields from Utilisateur
    @Query("SELECT new User(u.id, u.email, u.fileName, u.motDePasse, u.nom, u.prenom, u.role, u.token) " +
            "FROM User u WHERE u.nom = :nom")
    Optional<User> findByNom(@Param("nom") String nom);


    public void deleteUserById(Long id);

    @Query("SELECT u.id FROM User u WHERE u.email = :email")
    Tuple findIdByEmail(@Param("email") String email);

    @Query("SELECT u.id FROM User u WHERE u.nom = :nom")
    Long findIdByNom(@Param("nom") String nom);

    // Utiliser un Tuple si nécessaire pour des retours plus complexes
    @Query("SELECT u.id FROM User u WHERE u.nom = :nom")
    Tuple findIdByUsername(@Param("nom") String nom);





    @Query("SELECT COUNT(u) FROM User u WHERE u.role = 'admin'")
    Long countAdminUsers();

    @Query("SELECT COUNT(u) FROM User u WHERE u.role = 'user'")
    Long countUserUsers();



    User findByemail(String email);

}
