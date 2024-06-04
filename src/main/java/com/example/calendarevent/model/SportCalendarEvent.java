package com.example.calendarevent.model;

import lombok.*;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "sports_events")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString @EqualsAndHashCode
public class SportCalendarEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sport_id")
    private int sportId;

    @Column(name = "site_id")
    private String siteId;

    @Temporal(TemporalType.DATE)
    @Column(name = "date")
    private Date date;
}
