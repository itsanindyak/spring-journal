package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.JournalEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


// MongoRepository< name of the entity , the datatype used for id in entity>

public interface JournalEntryRepository extends MongoRepository<JournalEntity, ObjectId> {
}
