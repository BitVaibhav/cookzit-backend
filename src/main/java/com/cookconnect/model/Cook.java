package com.cookconnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "cooks")
public class Cook {
    @Id
    private String id;
    private String name;
    private Double rating;
    private Integer reviews;
    private List<String> specialties;
    private String location;
    private String price;
    private String experience;
    private String bio;
    private Boolean verified;
    private Boolean isVegOnly;

    public Cook() {
    }

    public Cook(String name, Double rating, Integer reviews, List<String> specialties,
            String location, String price, String experience, String bio, Boolean verified, Boolean isVegOnly) {
        this.name = name;
        this.rating = rating;
        this.reviews = reviews;
        this.specialties = specialties;
        this.location = location;
        this.price = price;
        this.experience = experience;
        this.bio = bio;
        this.verified = verified;
        this.isVegOnly = isVegOnly;
    }
}
