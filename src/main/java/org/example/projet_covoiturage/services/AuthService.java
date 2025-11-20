package org.example.projet_covoiturage.services;


import org.example.projet_covoiturage.entities.User;
import org.example.projet_covoiturage.repositories.UtilisateurRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.Optional;


@Service
public class AuthService {

    @Autowired
    private UtilisateurRepository userRepository;
   
   
    
    private static final SecureRandom secureRandom = new SecureRandom();
    private static final Base64.Encoder base64enocder = Base64.getUrlEncoder();
   

    public User register(User user) {


        if(checkUserExist(user)== true)
            return null;
        // Crypter le mot de passe avec BCrypt
        String hashedPassword = BCrypt.hashpw(user.getMotDePasse(), BCrypt.gensalt());
        user.setMotDePasse(hashedPassword);

        user.setToken(generateToken());
        
        return userRepository.save(user);

      

    }

    private String generateToken() {

        byte[] token = new byte[24];
        secureRandom.nextBytes(token);
        return base64enocder.encodeToString(token);

    }

    private boolean checkUserExist(User user) {
        User existingUser = userRepository.findById(user.getId()).orElse(null);

        if(existingUser == null)
            return false;
        return true;
    }

    public User login(User user) {
        User existingUser = userRepository.findByNom(user.getNom()).orElse(null);

        if (existingUser != null && BCrypt.checkpw(user.getMotDePasse(), existingUser.getMotDePasse())) {
            // Effacer le mot de passe avant de retourner l'utilisateur
            existingUser.setMotDePasse("");
            return existingUser;
        }

        return null;
    }
    public List<User> getAllAdmins() {
        return userRepository.findAll();
    }


    /*public Utilisateur updateUser(Utilisateur user) {
        Optional<Utilisateur> u = userRepository.findById((Long) user.getId());

        if(u.isPresent()) {
            return userRepository.save(user);}
        else {
            return null ;
        }
    }*/
    
    
    
    
    
    
    
    public User updateUser(User user) {
        Optional<User> u = userRepository.findById(user.getId());

        if (u.isPresent()) {
            User existingUser = u.get();

            if (!user.getMotDePasse().isEmpty()) {
            	 String hashedPassword = BCrypt.hashpw(user.getMotDePasse(), BCrypt.gensalt());
                existingUser.setMotDePasse(hashedPassword);
            }

            existingUser.setNom(user.getNom());
     
            existingUser.setEmail(user.getEmail());
       
            existingUser.setRole(user.getRole());
            existingUser.setToken(user.getToken());
         

            return userRepository.save(existingUser);
        } else {
            return null;
        }
    }
    
    
    
    
    

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }


    public User findUserById(Long id) {


            Optional<User> u = userRepository.findById(id);
            if (u.isPresent()) {
                return u.get();
            } else {
                return null;
            }

        }


   






    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
    
    
    
    
    
    
    
    
    
  

    
    
  
    public Optional<User> findByUsername(String nom) {
        return userRepository.findByNom(nom);
    }
    
    // Méthode pour récupérer l'ID par nom d'utilisateur
    public Long findIdByNom(String nom) {
        return userRepository.findIdByNom(nom);
    }
    
    
    
  
    
    
    
    
 
    
    public Long countAdminUsers() {
        return userRepository.countAdminUsers();
    }
    
    public Long countUserUsers() {
        return userRepository.countUserUsers();
    }
    
    
    
    
}

