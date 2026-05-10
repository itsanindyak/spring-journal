package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all-user")
    public ResponseEntity<?> getAllUser(){
        List<User> allUser = userService.getAll();

        if(allUser == null || allUser.isEmpty()){
            return new ResponseEntity<>("No user found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(allUser,HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try{
            userService.saveNewAdmin(user);

            return new ResponseEntity<>(user, HttpStatus.CREATED);

        }catch (Exception e){

            if (e.getMessage().contains("E11000")) {

                return new ResponseEntity<>(
                        "username already exists",
                        HttpStatus.CONFLICT
                );
            }

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }

    }
}
