package com.eventmanagement.eventmanagmentsystem.repository;
import com.eventmanagement.eventmanagmentsystem.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking, Long> { List<Booking> findByUserId(Long userId); }
