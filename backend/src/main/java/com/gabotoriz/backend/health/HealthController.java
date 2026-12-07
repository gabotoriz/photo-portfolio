package com.gabotoriz.backend.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class HealthController {
    @GetMapping("/health")
    public String health(){
        return "Backend funcionando correctamente";
    }
}
