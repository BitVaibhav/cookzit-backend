package com.cookconnect.controller;

import com.cookconnect.model.Cook;
import com.cookconnect.service.CookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cooks")
@CrossOrigin(origins = "http://localhost:5173")
public class CookController {

    @Autowired
    private CookService cookService;

    @GetMapping
    public List<Cook> getAllCooks() {
        return cookService.getAllCooks();
    }
}
