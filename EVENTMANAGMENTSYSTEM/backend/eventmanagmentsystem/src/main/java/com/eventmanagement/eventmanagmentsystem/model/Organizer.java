package com.eventmanagement.eventmanagmentsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name="organizers")
public class Organizer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long organizerId;
    @Column(nullable=false, length=150) private String organizerName;
    @Column(length=150) private String email;
    public Organizer() {}
    public Organizer(String name,String email){this.organizerName=name;this.email=email;}
    public Long getOrganizerId(){return organizerId;} public void setOrganizerId(Long v){organizerId=v;}
    public String getOrganizerName(){return organizerName;} public void setOrganizerName(String v){organizerName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
}
