package net.engineeringdigest.journalApp.entity;


import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;




// @Data does not always create a no-args constructor.
// Spring/MongoDB/Jackson often need a default constructor
// to create objects using reflection during deserialization.
// If fields are final or @NonNull, Lombok generates only
// a required-args constructor, so we add @NoArgsConstructor.


// POJO
@Document(collection = "journal")
@Data
@NoArgsConstructor
public class JournalEntity {

    @Id
    private String id;

    @NonNull
    private String title;

    @NonNull
    private String content;

    @NonNull
    private LocalDateTime date;


}
