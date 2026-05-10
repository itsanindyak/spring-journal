package net.engineeringdigest.journalApp.cache;

import net.engineeringdigest.journalApp.entity.AppConfigEntity;
import net.engineeringdigest.journalApp.repository.AppConfigRepository;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public Map<String,String> APP_CACHE ;
    private final AppConfigRepository appConfigRepository;

    public AppCache(AppConfigRepository appConfigRepository) {
        this.appConfigRepository = appConfigRepository;
    }


    @PostConstruct
    public void init(){
        APP_CACHE = new HashMap<>();
        List<AppConfigEntity> allConfig = appConfigRepository.findAll();
        for(AppConfigEntity config : allConfig){
            APP_CACHE.put(config.getKey(),config.getValue());
        }
    }
}
