package org.example.projet_covoiturage.services;


import org.example.projet_covoiturage.entities.User;
import org.example.projet_covoiturage.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public User createUtilisateur(User utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

    public List<User> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    public Optional<User> getUtilisateurById(Long id) {
        return utilisateurRepository.findById(id);
    }

    public User updateUtilisateur(User utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

    public void deleteUtilisateur(Long id) {
        utilisateurRepository.deleteById(id);
    }

}
