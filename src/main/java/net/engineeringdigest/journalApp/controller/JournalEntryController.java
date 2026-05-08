package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;
    private final UserService userService;

    public JournalEntryController(JournalEntryService journalEntryService, UserService userService) {
        this.journalEntryService = journalEntryService;
        this.userService = userService;
    }


    @PostMapping("{username}")
    @Transactional
    public ResponseEntity<?> createEntity(@RequestBody JournalEntity entry,@PathVariable String username) {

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

        return new ResponseEntity<>(entry,HttpStatus.CREATED);
    }

    @GetMapping("{username}")
    public ResponseEntity<?> getAll(@PathVariable String username ){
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

        Optional<JournalEntity> journalEntry = journalEntryService.getByID(id);
        if (journalEntry.isPresent()) {
            return new ResponseEntity<>(journalEntry.get(),HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteByID(@PathVariable ObjectId id){

        if(journalEntryService.
                getByID(id)
                .isEmpty()
        ){
            return new ResponseEntity<>(
                    "Journal not found",
                    HttpStatus.NOT_FOUND
            );
        }
        journalEntryService.deleteByID(id);

        return new ResponseEntity<>(
                "Journal deleted succesfully",
                HttpStatus.OK
        );
    }

}
