package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.api.Response.QuotesResponse;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.QuoteService;
import net.engineeringdigest.journalApp.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    private final UserService userService;
    private final QuoteService quoteService;

    public PublicController(UserService userService, QuoteService quoteService) {

        this.userService = userService;
        this.quoteService = quoteService;
    }

    @GetMapping("/health")
    public String healthCheck(){
        return "Ok";
    }

    @GetMapping("/quote")
    public ResponseEntity<?> getQuotes(){
        QuotesResponse[]  res =  quoteService.getQuotes();
        if(res.length == 0 ){
            return new ResponseEntity<>(
                    "INTERNAL_SERVER_ERROR",
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }

        return new ResponseEntity<>(
                res[0],
                HttpStatus.OK
        );
    }



    @PostMapping("create-user")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try{
            userService.saveNewuser(user);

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
