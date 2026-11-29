package com.eventmanagement.eventmanagmentsystem.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="bookings")
public class Booking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long bookingId;
    @ManyToOne(fetch=FetchType.EAGER, optional=false) @JoinColumn(name="user_id") private User user;
    @ManyToOne(fetch=FetchType.EAGER, optional=false) @JoinColumn(name="event_id") private Event event;
    private Integer quantity;
    @Column(precision=10,scale=2) private BigDecimal totalAmount;
    @Column(length=30) private String status="CONFIRMED";
    private LocalDateTime bookedAt=LocalDateTime.now();
    public Booking() {}
    public Long getBookingId(){return bookingId;} public void setBookingId(Long v){bookingId=v;}
    public User getUser(){return user;} public void setUser(User v){user=v;}
    public Event getEvent(){return event;} public void setEvent(Event v){event=v;}
    public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getBookedAt(){return bookedAt;} public void setBookedAt(LocalDateTime v){bookedAt=v;}
}
