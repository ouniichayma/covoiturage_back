package org.example.projet_covoiturage.controllers;


import org.example.projet_covoiturage.entities.Commentaire;
import org.example.projet_covoiturage.repositories.CommentaireRepository;
import org.example.projet_covoiturage.services.CommentaireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/commentaires")
public class CommentaireController {
	

    @Autowired
    private CommentaireService commentaireService;
    
    @Autowired
    private CommentaireRepository commentaireRepo;

 
    
    @PostMapping("/add")
    public Commentaire createCommentaire(@RequestBody Commentaire commentaire) {
        // Log received Commentaire object to debug
        System.out.println("Received Commentaire: " + commentaire);

        // Your logic to save the commentaire
        return commentaireService.createCommentaire(commentaire);
    }



  
    @GetMapping("/all")
    public ResponseEntity<List<Commentaire>> getAllCommentaires() {
        List<Commentaire> commentaires = commentaireService.getAllCommentaires();
        return new ResponseEntity<>(commentaires, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public Optional<Commentaire> getCommentaireById(@PathVariable Long id) {
        return commentaireService.getCommentaireById(id);
    }

    @PutMapping("/{id}")
    public Commentaire updateCommentaire(@PathVariable Long id, @RequestBody Commentaire commentaire) {
        commentaire.setId(id);
        return commentaireService.updateCommentaire(commentaire);
    }

    @DeleteMapping("/{id}")
    public void deleteCommentaire(@PathVariable Long id) {
        commentaireService.deleteCommentaire(id);
    }
    
    
    
    
    
	@PostMapping("/{id}/dislike")
	public ResponseEntity<Map<String, Integer>> dislikePost(@PathVariable Long id) {
	    Optional<Commentaire> post = commentaireRepo.findById(id);
	    if (post.isPresent()) {
	        Commentaire p = post.get();
	        p.setDislikes(p.getDislikes() + 1);
	        commentaireRepo.save(p);
	        Map<String, Integer> response = new HashMap<>();
	        response.put("likes", p.getLikes());
	        response.put("dislikes", p.getDislikes());
	        return ResponseEntity.ok(response);
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	
	
	
	 @PostMapping("/{id}/like")
	  public ResponseEntity<Map<String, Integer>> likePost(@PathVariable Long id) {
	    Optional<Commentaire> post = commentaireRepo.findById(id);
	    if (post.isPresent()) {
	    	Commentaire p = post.get();
	      p.setLikes(p.getLikes() + 1);
	      commentaireRepo.save(p);
	      Map<String, Integer> response = new HashMap<>();
	      response.put("likes", p.getLikes());
	      response.put("dislikes", p.getDislikes());
	      return ResponseEntity.ok(response);
	    } else {
	      return ResponseEntity.notFound().build();
	    }
	  }
	
	
	
	
	 @GetMapping("/{id}/likesAndDislikes")
	 public ResponseEntity<Map<String, Integer>> getLikesAndDislikes(@PathVariable Long id) {
	     Optional<Commentaire> post = commentaireRepo.findById(id);
	     if (post.isPresent()) {
	         Commentaire p = post.get();
	         Map<String, Integer> response = new HashMap<>();
	         response.put("likes", p.getLikes());
	         response.put("dislikes", p.getDislikes());
	         return ResponseEntity.ok(response);
	     } else {
	         return ResponseEntity.notFound().build();
	     }
	 }

}
