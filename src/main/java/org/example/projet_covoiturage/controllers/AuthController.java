package org.example.projet_covoiturage.controllers;


import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.Tuple;
import jakarta.servlet.ServletContext;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.example.projet_covoiturage.domaine.Response;
import org.example.projet_covoiturage.entities.User;
import org.example.projet_covoiturage.repositories.UtilisateurRepository;
import org.example.projet_covoiturage.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/Auth")
public class AuthController {
	 @Autowired
	    private AuthService authService;
	 
	 @Autowired
	    private UtilisateurRepository utilisateurRepository;
	 
	 
	
	@Autowired  ServletContext context;

	
	    /*
	    @PostMapping("/register")
	    public Utilisateur register(@RequestBody Utilisateur user) {
	        return authService.register(user);
	    }
	    */
	    
	    
	
	@PostMapping("/register")
	 public ResponseEntity<Response> createUser (@RequestParam("file") MultipartFile file,
												 @RequestParam("user") String user) throws JsonParseException , JsonMappingException , Exception
	 {
		 System.out.println("Ok .............");
		 User use = new ObjectMapper().readValue(user, User.class);
       boolean isExit = new File(context.getRealPath("/Images/")).exists();
       if (!isExit)
       {
       	new File (context.getRealPath("/Images/")).mkdir();
       	System.out.println("mk dir.............");
       }
       String filename = file.getOriginalFilename();
       String newFileName = FilenameUtils.getBaseName(filename)+"."+FilenameUtils.getExtension(filename);
       File serverFile = new File (context.getRealPath("/Images/"+File.separator+newFileName));
       try
       {
       	System.out.println("Image");
       	 FileUtils.writeByteArrayToFile(serverFile,file.getBytes());
       	 
       }catch(Exception e) {
       	e.printStackTrace();
       }

      
       use.setFileName(newFileName);
		 User us = authService.register(use);
       if (us != null)
       {
       	return new ResponseEntity<Response>(new Response (""),HttpStatus.OK);
       }
       else
       {
       	return new ResponseEntity<Response>(new Response ("User not saved"),HttpStatus.BAD_REQUEST);	
       }
	 }
	
	 @GetMapping(path="/Imgarticles/{id}")
	 public byte[] getPhoto(@PathVariable("id") Long id) throws Exception{
		 User User   = authService.findById(id).get();
		 return Files.readAllBytes(Paths.get(context.getRealPath("/Images/")+User.getFileName()));
	 }
	 
	    
	    
	    
	    
	    
	    

	    @PostMapping("/login")
	    public User login(@RequestBody User user) {

	        return authService.login(user);
	    }

	    
	    
	    
	    
	    @GetMapping("/user/{nom}/id")
	    public ResponseEntity<Long> findUserIdByUsername(@PathVariable String nom) {
	        Long userId = utilisateurRepository.findIdByNom(nom);
	        if (userId == null) {
	            return ResponseEntity.notFound().build();
	        }
	        return ResponseEntity.ok(userId);
	    }
	    
	    
	   

	
	   
	    @GetMapping("/users/{email}/id")
	    public ResponseEntity<Long> findIdByEmail(@PathVariable String email) {
	        Tuple tuple = utilisateurRepository.findIdByEmail(email);
	        if (tuple == null || tuple.get(0) == null) {
	            return ResponseEntity.notFound().build();
	        }
	        Long userId = tuple.get(0, Long.class);
	        return ResponseEntity.ok(userId);
	    }

	    @GetMapping(path="/Alluser")
	    public List <User>getAllAdmins(){
	        return authService.getAllAdmins();
	    }


	@PutMapping(path = "/update")
	public User updateUser(@RequestBody User user) {
		return authService.updateUser(user);
	}

	  
	    
	    @DeleteMapping(path ="delete/{id}")
	    public void DeleteUser(@PathVariable Long id) {
	        authService.deleteUserById(id);
	    }


	    @GetMapping(path ="/FindById/{id}")
	    public ResponseEntity<User> findById(@PathVariable Long id) {
	        Optional<User> user = authService.findById(id);
	        return user.map(ResponseEntity::ok)

	                .orElseGet(() -> ResponseEntity.notFound()
	                        .build());

	    }

	    
	    
	  

	    // Endpoint pour récupérer l'ID par nom
	    @GetMapping("/users/{nom}/id")
	    public ResponseEntity<Long> findIdByNom(@PathVariable String nom) {
	        Long userId = authService.findIdByNom(nom);
	        if (userId != null) {
	            return ResponseEntity.ok(userId);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
		    
		  
	 
	    
	    
	    
	    

	    
	    
	    
	
}
