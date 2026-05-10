package net.engineeringdigest.journalApp.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;


// @Data does not always create a no-args constructor.
// Spring/MongoDB/Jackson often need a default constructor
// to create objects using reflection during deserialization.
// If fields are final or @NonNull, Lombok generates only
// a required-args constructor, so we add @NoArgsConstructor.


// POJO
@Document(collection = "app_config")
@Data
@NoArgsConstructor
public class AppConfigEntity {

    @Id
    private String id;

    @NonNull
    private String key;

    @NonNull
    private String value;


}
