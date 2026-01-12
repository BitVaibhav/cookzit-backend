package com.cookconnect.config;

import com.cookconnect.model.Cook;
import com.cookconnect.repository.CookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer {

        @Bean
        CommandLineRunner initDatabase(CookRepository repository) {
                return args -> {
                        if (repository.count() == 0) {
                                repository.saveAll(Arrays.asList(
                                                new Cook("Anita Sharma", 4.8, 120,
                                                                Arrays.asList("North Indian", "Punjabi"),
                                                                "Sector 45, Gurgaon", "₹4000/mo", "8 years",
                                                                "Specialist in authentic North Indian cuisine. I ensure hygiene and use less oil.",
                                                                true, false),
                                                new Cook("Rajesh Kumar", 4.6, 85,
                                                                Arrays.asList("South Indian", "Healthy"),
                                                                "Indiranagar, Bangalore", "₹3500/mo", "5 years",
                                                                "Expert in healthy South Indian breakfasts and millet-based diets. Punctual and clean.",
                                                                true, true),
                                                new Cook("Sunita Verma", 4.9, 200,
                                                                Arrays.asList("Maharashtrian", "Gujarati"),
                                                                "Andheri West, Mumbai", "₹5000/mo", "12 years",
                                                                "I bring the taste of home to your table. Expert in Thalis and festival specials. Expert in Maharashtrian cuisine.",
                                                                true, true),
                                                new Cook("Maria D'Souza", 4.7, 95, Arrays.asList("Goan", "Continental"),
                                                                "Panjim, Goa",
                                                                "₹800/visit", "6 years",
                                                                "Professional chef turned home cook. I can prepare exotic weekend meals and continentals.",
                                                                true, false),
                                                new Cook("Amit Patel", 4.5, 78, Arrays.asList("Gujarati", "Rajasthani"),
                                                                "Satellite, Ahmedabad",
                                                                "₹3800/mo", "10 years",
                                                                "Master of vegetarian delights. Specialized in Thalis, Dhokla, and Dal Baati Churma.",
                                                                true, true),
                                                new Cook("Sneha Reddy", 4.8, 150, Arrays.asList("Hyderabadi", "Andhra"),
                                                                "Banjara Hills, Hyderabad", "₹4500/mo", "7 years",
                                                                "Spicy and authentic Andhra meals. Famous for Hyderabadi Biryani and Gongura Pachadi.",
                                                                true, false),
                                                new Cook("Vikram Singh", 4.6, 60,
                                                                Arrays.asList("Pahadi", "North Indian"),
                                                                "Rajpur Road, Dehradun", "₹3200/mo", "4 years",
                                                                "Simple, healthy, and rustic Pahadi food. I cook with local spices and traditional methods.",
                                                                true, true),
                                                new Cook("Priya Menon", 4.9, 210,
                                                                Arrays.asList("Kerala", "South Indian"),
                                                                "Kochi, Kerala",
                                                                "₹4200/mo", "15 years",
                                                                "Traditional Kerala Sadya specialist. Expert in coconut-based curries and Appams.",
                                                                true, true),
                                                new Cook("Rohan Das", 4.7, 110, Arrays.asList("Bengali", "Odia"),
                                                                "Salt Lake, Kolkata",
                                                                "₹3600/mo", "9 years",
                                                                "Fish curry expert. Authentic Maach-Bhaat and Mustard Fish preparations.",
                                                                true, false)));
                                System.out.println("Data Seeding: 9 cooks added to database.");
                        }
                };
        }
}
