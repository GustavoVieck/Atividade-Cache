package cache.vieck.controller;

import cache.vieck.entity.Heroi;
import cache.vieck.service.HeroiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

    @RestController
    @RequestMapping("/herois")
    public class HeroiController {

        @Autowired
        private HeroiService service;

        @GetMapping("/{id}")
        public Heroi buscar(@PathVariable Integer id) {
            return service.buscarPorId(id);
        }
    }

