package org.example.projet_covoiturage.services;

import org.example.projet_covoiturage.entities.Trajet;
import org.example.projet_covoiturage.repositories.TrajetRepository;
import org.example.projet_covoiturage.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrajetService {
    @Autowired
    private TrajetRepository trajetRepository;
    @Autowired
    private UtilisateurRepository utilisateurRepository;









    public List<Trajet> getAllTrajets() {
        return trajetRepository.findAllTrajets();
    }



    public Long getUserIdByUsername(String username) {
        return utilisateurRepository.findIdByNom(username);
    }



    public Trajet save(Trajet trajet) {
        return trajetRepository.save(trajet);
    }





    public Optional<Trajet> getTrajetById(Long id) {
        return trajetRepository.findById(id);
    }

    public Trajet updateTrajet(Trajet trajet) {
        return trajetRepository.save(trajet);
    }

    public void deleteTrajet(Long id) {
        trajetRepository.deleteById(id);
    }

    public Optional<Trajet> findById(Long id) {
        return trajetRepository.findById(id);
    }
}