package net.engineeringdigest.journalApp.repository;


import net.engineeringdigest.journalApp.entity.User;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserRepositoryImpl {

    private  final MongoTemplate mongoTemplate;

    public UserRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<User> getUser(){
        Query query = new Query();

        query.addCriteria(Criteria.where("email").regex("[a-z0-9]+@[a-z]+\\.[a-z]{2,3}"));
        query.addCriteria(Criteria.where("sentimentAnalysis").exists(true));
//        query.addCriteria(Criteria.where("username").nin("anin-20"));

        List<User> list = mongoTemplate.find(query,User.class);
        return list;

    }
}
