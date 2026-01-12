package com.cookconnect.service;

import com.cookconnect.model.Cook;
import com.cookconnect.repository.CookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CookService {

    @Autowired
    private CookRepository cookRepository;

    public List<Cook> getAllCooks() {
        return cookRepository.findAll();
    }
}
