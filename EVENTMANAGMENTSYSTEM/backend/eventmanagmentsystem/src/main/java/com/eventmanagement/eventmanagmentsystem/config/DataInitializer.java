package com.eventmanagement.eventmanagmentsystem.config;

import com.eventmanagement.eventmanagmentsystem.model.*;
import com.eventmanagement.eventmanagmentsystem.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(UserRepository users, CategoryRepository categories, VenueRepository venues, OrganizerRepository organizers, EventRepository events) {
        return args -> {
            if (users.findByEmail("admin@gmail.com").isEmpty()) users.save(new User("Administrator","admin@gmail.com","admin123","ADMIN"));
            if (users.findByEmail("user@gmail.com").isEmpty()) users.save(new User("Demo User","user@gmail.com","user123","USER"));
            if (categories.count()==0) { categories.save(new Category("Conference")); categories.save(new Category("Concert")); categories.save(new Category("Workshop")); categories.save(new Category("Wedding")); }
            Venue venue;
            if (venues.count()==0) { venue=new Venue(); venue.setVenueName("Bangalore Convention Centre"); venue.setAddress("Whitefield Main Road"); venue.setCity("Bengaluru"); venue.setCapacity(500); venue.setPrice(new BigDecimal("25000")); venues.save(venue); }
            else venue=venues.findAll().get(0);
            Organizer org;
            if (organizers.count()==0) { org=new Organizer("Eventify Team","events@example.com"); organizers.save(org); }
            else org=organizers.findAll().get(0);
            if (events.count()==0) {
                Event e=new Event(); e.setEventName("Tech Innovation Summit"); e.setDescription("A one-day event for technology, startups and innovation."); e.setEventDate(LocalDate.now().plusDays(10)); e.setStartTime(LocalTime.of(10,0)); e.setEndTime(LocalTime.of(17,0)); e.setCategory(categories.findAll().get(0)); e.setVenue(venue); e.setOrganizer(org); e.setCapacity(500); e.setPrice(new BigDecimal("499")); e.setStatus("UPCOMING"); events.save(e);
            }
        };
    }
}
