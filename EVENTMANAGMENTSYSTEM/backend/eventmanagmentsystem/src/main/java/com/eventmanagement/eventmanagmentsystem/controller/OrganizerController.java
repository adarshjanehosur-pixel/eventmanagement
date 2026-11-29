package com.eventmanagement.eventmanagmentsystem.controller;
import com.eventmanagement.eventmanagmentsystem.model.Organizer; import com.eventmanagement.eventmanagmentsystem.repository.OrganizerRepository;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/organizers") public class OrganizerController { private final OrganizerRepository repo; public OrganizerController(OrganizerRepository r){repo=r;} @GetMapping public List<Organizer> all(){return repo.findAll();} @PostMapping public Organizer add(@RequestBody Organizer o){return repo.save(o);} }
