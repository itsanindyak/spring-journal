package net.engineeringdigest.journalApp.controller;

import com.mongodb.DuplicateKeyException;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try{
            userService.saveEntry(user);

            return new ResponseEntity<>(user,HttpStatus.CREATED);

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

    @GetMapping
    public List<User> getAll(){

        return userService.getAll();

    }

    @PutMapping("{id}")
    public ResponseEntity<?> updateUser(@RequestBody User user,@PathVariable ObjectId id){

        Optional<User> userInDb = userService.getByID(id);

        if(userInDb.isEmpty()
        ){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }

        User existingUser = userInDb.get();

        if(StringUtils.hasText(user.getUsername())) {
            existingUser.setUsername(user.getUsername());
        }

        if(StringUtils.hasText(user.getPassword())) {
            existingUser.setPassword(user.getPassword());
        }

        try {
            userService.saveEntry(userInDb.get());

            return new ResponseEntity<>("userdata updated successfully",HttpStatus.OK);
        }catch (DuplicateKeyException e){

            return new ResponseEntity<>("username already exists",HttpStatus.BAD_REQUEST);
        }



    }

    @GetMapping("{id}")
    public ResponseEntity<User> getByID(@PathVariable ObjectId id){

        Optional<User> user = userService.getByID(id);

        if (user.isPresent()) {
            return new ResponseEntity<>(user.get(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteByID(@PathVariable ObjectId id){

        if(userService.
                getByID(id)
                .isEmpty()
        ){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }
        userService.deleteByID(id);

        return new ResponseEntity<>(
                "user deleted succesfully",
                HttpStatus.OK
        );
    }

}
