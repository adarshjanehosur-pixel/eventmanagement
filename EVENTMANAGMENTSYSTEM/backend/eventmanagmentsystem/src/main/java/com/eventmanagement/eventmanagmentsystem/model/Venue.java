package com.eventmanagement.eventmanagmentsystem.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="venues")
public class Venue {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long venueId;
    @Column(nullable=false, length=150) private String venueName;
    @Column(nullable=false, length=255) private String address;
    @Column(nullable=false, length=100) private String city;
    private Integer capacity;
    @Column(precision=10, scale=2) private BigDecimal price;
    public Venue() {}
    public Long getVenueId(){return venueId;} public void setVenueId(Long v){venueId=v;}
    public String getVenueName(){return venueName;} public void setVenueName(String v){venueName=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public String getCity(){return city;} public void setCity(String v){city=v;}
    public Integer getCapacity(){return capacity;} public void setCapacity(Integer v){capacity=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
}
