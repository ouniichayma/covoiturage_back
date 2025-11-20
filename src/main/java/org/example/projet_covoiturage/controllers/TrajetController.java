package org.example.projet_covoiturage.controllers;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletContext;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.example.projet_covoiturage.domaine.Response;
import org.example.projet_covoiturage.entities.Trajet;
import org.example.projet_covoiturage.entities.User;
import org.example.projet_covoiturage.exeption.ResourceNotFoundException;
import org.example.projet_covoiturage.repositories.TrajetRepository;
import org.example.projet_covoiturage.repositories.UtilisateurRepository;
import org.example.projet_covoiturage.services.TrajetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/Trajets")
public class TrajetController {

    @Autowired
    private TrajetService trajetService;
    @Autowired
    ServletContext context;
    @Autowired
    TrajetRepository repository;



    @Autowired
    UtilisateurRepository utilisateurRepository;
















    @GetMapping("/all")
    public List<Trajet> getAllTickets() {
        List<Trajet> trajets = trajetService.getAllTrajets();
        System.out.println("Trajets récupérés : " + trajets); // Log pour voir la liste des trajets
        return trajets;
    }


    @GetMapping(path = "/images/{id}")
    public byte[] getPhoto(@PathVariable("id") Long id) throws Exception {
        Trajet trajet = trajetService.findById(id).orElseThrow(() -> new Exception("Trajet not found"));
        return Files.readAllBytes(Paths.get(context.getRealPath("/Images/")+ trajet.getFilename()));
    }






    @PostMapping("/add")
    public ResponseEntity<Response> createTicket(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam("trajet") String trajetJson) throws JsonParseException, JsonMappingException, IOException {

        Trajet trajet = new ObjectMapper().readValue(trajetJson, Trajet.class);

        // Handle file upload
        if (file != null && !file.isEmpty()) {
            String filename = file.getOriginalFilename();
            String newFileName = FilenameUtils.getBaseName(filename) + "." + FilenameUtils.getExtension(filename);
            File serverFile = new File(context.getRealPath("/Images/" + newFileName));

            try {
                FileUtils.writeByteArrayToFile(serverFile, file.getBytes());
                trajet.setFilename(newFileName); // Set file name in Ticket entity
            } catch (IOException e) {
                e.printStackTrace();
                return new ResponseEntity<Response>(new Response("Failed to upload file"), HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }

        // Save ticket using service
        Trajet savedTrajet = trajetService.save(trajet);

        if (savedTrajet != null) {
            return new ResponseEntity<Response>(new Response(""), HttpStatus.OK);
        } else {
            return new ResponseEntity<Response>(new Response("Trajet not saved"), HttpStatus.BAD_REQUEST);
        }
    }







    @GetMapping("/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable(value = "id") Long trajetId) {
        try {
            Trajet trajet = trajetService.getTrajetById(trajetId)
                    .orElseThrow(() -> new ResourceNotFoundException("trajet not found with id: " + trajetId));
            return ResponseEntity.ok(trajet);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
/*
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTicket(@PathVariable("id") Long id, @RequestBody Trajet updatedtrajet) {
        try {
            Trajet existingTrajet = trajetService.getTrajetById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
            existingTrajet.setDepart(updatedtrajet.getDepart());
            existingTrajet.setDestination(updatedtrajet.getDestination());
            existingTrajet.setDate(updatedtrajet.getDate());
            existingTrajet.setNbPlace(updatedtrajet.getNbPlace());
            existingTrajet.setType(updatedtrajet.getType());
            existingTrajet.setPrix(updatedtrajet.getPrix());

            // Set other properties as needed

            Trajet savedTicket = trajetService.updateTrajet(existingTrajet);
            return ResponseEntity.ok(savedTicket);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

*/



    @PutMapping(path = "/update")
    public Trajet updateTrajet(@RequestBody Trajet trajet) {

        return trajetService.updateTrajet(trajet);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable(value = "id") Long ticketId) {
        try {
            trajetService.deleteTrajet(ticketId);
            return ResponseEntity.ok("Ticket deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to delete ticket");
        }
    }














    @GetMapping("/email/{email}")
    public ResponseEntity<List<Trajet>> getTicketsByUsername(@PathVariable String email) {
        User utilisateur = utilisateurRepository.findByemail(email);
        if (utilisateur == null) {
            return ResponseEntity.notFound().build();
        }
        List<Trajet> tickets = repository.findByUtilisateurAuteur(utilisateur);
        return ResponseEntity.ok(tickets);
    }
}
