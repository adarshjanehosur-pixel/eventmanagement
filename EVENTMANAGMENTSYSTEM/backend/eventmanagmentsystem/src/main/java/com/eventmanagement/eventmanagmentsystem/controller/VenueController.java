package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.Venue; import com.eventmanagement.eventmanagmentsystem.repository.VenueRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/venues") public class VenueController {
 private final VenueRepository repo; public VenueController(VenueRepository r){repo=r;}
 @GetMapping public List<Venue> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Venue> one(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PostMapping public Venue add(@RequestBody Venue v){return repo.save(v);}
 @PutMapping("/{id}") public ResponseEntity<Venue> update(@PathVariable Long id,@RequestBody Venue v){return repo.findById(id).map(old->{old.setVenueName(v.getVenueName());old.setAddress(v.getAddress());old.setCity(v.getCity());old.setCapacity(v.getCapacity());old.setPrice(v.getPrice());return ResponseEntity.ok(repo.save(old));}).orElseGet(()->ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
