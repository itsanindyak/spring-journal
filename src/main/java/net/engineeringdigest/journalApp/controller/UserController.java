package net.engineeringdigest.journalApp.controller;

import com.mongodb.DuplicateKeyException;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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


    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User existingUser = userService.findByUsername(username);

        if(existingUser == null){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }

        if(StringUtils.hasText(user.getUsername())) {
            existingUser.setUsername(user.getUsername());
        }

        if(StringUtils.hasText(user.getPassword())) {
            existingUser.setPassword(user.getPassword());
        }

        try {
            userService.saveEntry(existingUser);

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

    @DeleteMapping
    public ResponseEntity<?> delete(@PathVariable ObjectId id){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User existingUser = userService.findByUsername(username);

        if( existingUser == null
        ){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }

        userService.deleteByID(existingUser.getId());

        return new ResponseEntity<>(
                "user deleted successfully",
                HttpStatus.OK
        );
    }

}
