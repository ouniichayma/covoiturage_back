package org.example.projet_covoiturage.controllers;


import org.example.projet_covoiturage.entities.User;
import org.example.projet_covoiturage.services.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {
	 @Autowired
	    private UtilisateurService utilisateurService;

	    @PostMapping
	    public User createUtilisateur(@RequestBody User utilisateur) {
	        return utilisateurService.createUtilisateur(utilisateur);
	    }

	    @GetMapping
	    public List<User> getAllUtilisateurs() {
	        return utilisateurService.getAllUtilisateurs();
	    }

	    @GetMapping("/{id}")
	    public Optional<User> getUtilisateurById(@PathVariable Long id) {
	        return utilisateurService.getUtilisateurById(id);
	    }

	    @PutMapping("/{id}")
	    public User updateUtilisateur(@PathVariable Long id, @RequestBody User utilisateur) {
	        utilisateur.setId(id);
	        return utilisateurService.updateUtilisateur(utilisateur);
	    }

	    @DeleteMapping("/{id}")
	    public void deleteUtilisateur(@PathVariable Long id) {
	        utilisateurService.deleteUtilisateur(id);
	    }
}
