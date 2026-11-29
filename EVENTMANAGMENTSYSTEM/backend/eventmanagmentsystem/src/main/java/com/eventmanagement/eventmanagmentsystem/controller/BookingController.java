package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.*; import com.eventmanagement.eventmanagmentsystem.repository.*;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.math.BigDecimal; import java.util.*;
@RestController @RequestMapping("/bookings") public class BookingController {
 private final BookingRepository bookings; private final UserRepository users; private final EventRepository events;
 public BookingController(BookingRepository b,UserRepository u,EventRepository e){bookings=b;users=u;events=e;}
 @GetMapping public List<Booking> all(){return bookings.findAll();}
 @GetMapping("/user/{userId}") public List<Booking> byUser(@PathVariable Long userId){return bookings.findByUserId(userId);}
 @PostMapping public ResponseEntity<?> add(@RequestBody Map<String,Object>b){try{Long uid=Long.valueOf(b.get("userId").toString()),eid=Long.valueOf(b.get("eventId").toString());int qty=Integer.parseInt(b.get("quantity").toString());if(qty<1)throw new IllegalArgumentException("Quantity must be at least 1");User u=users.findById(uid).orElseThrow(()->new IllegalArgumentException("User not found"));Event e=events.findById(eid).orElseThrow(()->new IllegalArgumentException("Event not found"));if(e.getCapacity()!=null && qty>e.getCapacity())throw new IllegalArgumentException("Quantity exceeds event capacity");Booking x=new Booking();x.setUser(u);x.setEvent(e);x.setQuantity(qty);x.setTotalAmount(e.getPrice().multiply(BigDecimal.valueOf(qty)));return ResponseEntity.ok(bookings.save(x));}catch(Exception e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!bookings.existsById(id))return ResponseEntity.notFound().build();bookings.deleteById(id);return ResponseEntity.noContent().build();}
}
