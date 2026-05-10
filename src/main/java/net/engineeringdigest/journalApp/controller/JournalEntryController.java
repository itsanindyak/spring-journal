package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;
    private final UserService userService;

    public JournalEntryController(JournalEntryService journalEntryService, UserService userService) {
        this.journalEntryService = journalEntryService;
        this.userService = userService;
    }


    @PostMapping
    @Transactional
    public ResponseEntity<?> createEntity(@RequestBody JournalEntity entry) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userService.findByUsername(username);

        if(user == null){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }

        entry.setDate(LocalDateTime.now());
        entry.setId(null);

        JournalEntity savedJournal = journalEntryService.saveEntry(entry);

        user.getJournalEntities().add(savedJournal);

        userService.saveEntry(user);

        return new ResponseEntity<>(savedJournal,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll(){

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userService.findByUsername(username);

        if(user == null){
            return new ResponseEntity<>(
                    "user not found",
                    HttpStatus.NOT_FOUND
            );
        }

        List<JournalEntity> journal =  user.getJournalEntities();

        return new ResponseEntity<>(
                journal,
                HttpStatus.OK
        );

    }

    @GetMapping("id/{id}")
    public ResponseEntity<JournalEntity> getByID(@PathVariable ObjectId id){

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userService.findByUsername(username);

        List<JournalEntity> collect = user.getJournalEntities()
                .stream()
                .filter(x -> x.getId().equals(id.toString()))
                .collect(Collectors.toList());

        if(!collect.isEmpty()){
            Optional<JournalEntity> journalEntry = journalEntryService.getByID(id);
            if (journalEntry.isPresent()) {
                return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
            }

        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteByID(@PathVariable ObjectId id){

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        if(journalEntryService.
                getByID(id)
                .isEmpty()
        ){
            return new ResponseEntity<>(
                    "Journal not found",
                    HttpStatus.NOT_FOUND
            );
        }
        journalEntryService.deleteByID(id,username);

        return new ResponseEntity<>(
                "Journal deleted succesfully",
                HttpStatus.OK
        );
    }

}
