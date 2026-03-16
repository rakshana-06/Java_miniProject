package com.employee.login.service;

import com.employee.login.model.User;
import com.employee.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Use encoder to match encrypted password
    public User authenticate(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }

public boolean changePassword(String username, String oldPassword, String newPassword) {
    User user = userRepository.findByUsername(username);
    if (user != null && passwordEncoder.matches(oldPassword, user.getPassword())) {
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return true;
    }
    return false;
}
}



/*@PostConstruct
public void encryptPasswordForTesting() {
    User user = userRepository.findByUsername("admin");
    if (user != null) {
        String rawPassword = "admin1234"; // whatever your correct password is
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
        System.out.println("Password for 'admin' encrypted and saved.");
    }
}
}

//@PostConstruct
//public void encryptAllPasswordsOnce() {
//    List<User> users = userRepository.findAll();
  //  for (User user : users) {
    //    String currentPassword = user.getPassword();
      //  if (!currentPassword.startsWith("$2a$")) { // check if not already encrypted
        //    user.setPassword(passwordEncoder.encode(currentPassword));
          //  userRepository.save(user);
            //System.out.println("Encrypted password for user: " + user.getUsername());*/
        
    


