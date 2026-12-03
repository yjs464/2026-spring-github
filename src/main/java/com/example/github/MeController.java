package com.example.github;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    public record MeResponse(String name) {
    }

    @GetMapping("/api/me")
    public MeResponse me() {
        return new MeResponse("유준수");
    }

}
