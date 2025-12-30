package cache.vieck.service;

import cache.vieck.entity.Heroi;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HeroiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String url = "http://localhost:3001/heroes";

    public Heroi buscarHeroi(Integer id) {
        return restTemplate.getForObject(url + "/" + id, Heroi.class);
    }
}
