package com.eventmanagement.eventmanagmentsystem.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name="events")
public class Event {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long eventId;
    @Column(nullable=false,length=150) private String eventName;
    @Column(columnDefinition="TEXT") private String description;
    @Column(nullable=false) private LocalDate eventDate;
    private LocalTime startTime;
    private LocalTime endTime;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="category_id") private Category category;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="venue_id") private Venue venue;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="organizer_id") private Organizer organizer;
    private Integer capacity;
    @Column(precision=10,scale=2) private BigDecimal price = BigDecimal.ZERO;
    @Column(length=30) private String status = "UPCOMING";

    public Event() {}
    public Long getEventId(){return eventId;} public void setEventId(Long v){eventId=v;}
    public String getEventName(){return eventName;} public void setEventName(String v){eventName=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public LocalDate getEventDate(){return eventDate;} public void setEventDate(LocalDate v){eventDate=v;}
    public LocalTime getStartTime(){return startTime;} public void setStartTime(LocalTime v){startTime=v;}
    public LocalTime getEndTime(){return endTime;} public void setEndTime(LocalTime v){endTime=v;}
    public Category getCategory(){return category;} public void setCategory(Category v){category=v;}
    public Venue getVenue(){return venue;} public void setVenue(Venue v){venue=v;}
    public Organizer getOrganizer(){return organizer;} public void setOrganizer(Organizer v){organizer=v;}
    public Integer getCapacity(){return capacity;} public void setCapacity(Integer v){capacity=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
