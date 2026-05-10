package net.engineeringdigest.journalApp.service;


import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {


    private final UserRepository userRepository;

    private static final PasswordEncoder passEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public  void  saveNewuser(User user){

        user.setPassword(passEncoder.encode(user.getPassword()));
        user.setRole(Arrays.asList("USER"));

        userRepository.save(user);
    }

    public  void  saveNewAdmin(User user){

        user.setPassword(passEncoder.encode(user.getPassword()));
        user.setRole(Arrays.asList("USER","ADMIN"));

        userRepository.save(user);
    }

    public void saveEntry(User user){
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> getByID(ObjectId id){

        return  userRepository.findById(id.toString());
    }

    public void deleteByID(String id){
        userRepository.deleteById(id);
    }

    public User findByUsername(String username){
        return userRepository.findByUsername(username);
    }

}


