package net.engineeringdigest.journalApp.service;


import net.engineeringdigest.journalApp.entity.JournalEntity;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {


    private final JournalEntryRepository journalEntryRepository;
    private final UserService userService;

    public JournalEntryService(JournalEntryRepository journalEntryRepository,UserService userService) {
        this.journalEntryRepository = journalEntryRepository;
        this.userService = userService;
    }

    public JournalEntity saveEntry(JournalEntity journalEntity){
        return journalEntryRepository.save(journalEntity);
    }

    public List<JournalEntity> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntity> getByID(ObjectId id){
        return  journalEntryRepository.findById(id.toString());
    }

    public void deleteByID(ObjectId id,String username){
        User user = userService.findByUsername(username);
        user.getJournalEntities().removeIf(x -> x.getId().equals(id.toString()));
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id.toString());
    }

}


