package com.celebconfirm.celebrityservice.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Celebrity extends Profile {
    @Column(length = 1000)
    private String bio;

    private String city;
    private Double baseRatePerHour;
    private String profileImageUrl;

    @ManyToOne
    private CelebrityCategory category;

    @OneToMany(mappedBy = "celebrity")
    private List<Booking> bookings;
}
