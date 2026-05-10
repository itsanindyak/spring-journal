package net.engineeringdigest.journalApp.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class RedisService {

    private final RedisTemplate redisTemplate;
    private final ObjectMapper mapper;

    public RedisService(RedisTemplate redisTemplate, ObjectMapper mapper) {
        this.redisTemplate = redisTemplate;
        this.mapper = mapper;
    }

    public <T> T get(String key,Class<T> entity){
        try{
            Object o = redisTemplate.opsForValue().get(key);

            if (o == null) {
                return null;
            }

            return mapper.readValue(o.toString(),entity);

        } catch (JsonProcessingException e) {
            log.error("RedisService: "+e);
            return null;
        }
    }

    public void set(String key,Object o, Long ttl){
        try{

            String jsonValue  = mapper.writeValueAsString(o);
            redisTemplate.opsForValue().set(key,jsonValue,ttl, TimeUnit.SECONDS);


        } catch (JsonProcessingException e) {
            log.error("RedisService: "+e);
        }
    }
}
