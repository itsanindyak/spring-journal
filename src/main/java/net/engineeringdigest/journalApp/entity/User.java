package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document
@Data
@NoArgsConstructor
public class User {

    @Id
    private String id;

    // indexed not automatically done. Add `spring.data.mongodb.auto-index-creation=true` in properties
    @Indexed(unique = true)
    @NonNull
    private String username;


    private String email;

    @NonNull
    private Boolean sentimentAnalysis;

    @NonNull
    private  String password;

    @NonNull
    private List<String> role;

    @DBRef
    private List<JournalEntity> journalEntities = new ArrayList<>();


}
