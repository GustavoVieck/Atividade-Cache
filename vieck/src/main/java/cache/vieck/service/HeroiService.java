package cache.vieck.service;

import cache.vieck.entity.Heroi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class HeroiService {

    @Autowired
    private HeroiClient heroiClient;

    @Cacheable(cacheNames = "herois", keyGenerator = "herosCustomKey")
    public Heroi buscarPorId(Integer id) {
        System.out.println("DEU CERTO");
        return heroiClient.buscarHeroi(id);
    }
}