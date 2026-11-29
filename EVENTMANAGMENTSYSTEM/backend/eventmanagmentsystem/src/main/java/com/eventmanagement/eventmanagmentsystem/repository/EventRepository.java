package com.eventmanagement.eventmanagmentsystem.repository;
import com.eventmanagement.eventmanagmentsystem.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EventRepository extends JpaRepository<Event, Long> {}
