package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


// MongoRepository< name of the entity , the datatype used for id in entity>

public interface UserRepository extends MongoRepository<User, String> {
    public User findByUsername(String username);

    void deleteById(String id);
}
