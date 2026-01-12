package com.cookconnect.repository;

import com.cookconnect.model.Cook;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CookRepository extends MongoRepository<Cook, String> {
}
