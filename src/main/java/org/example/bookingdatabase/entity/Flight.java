package org.example.bookingdatabase.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookingdatabase.converter.DurationConverter;
import org.example.bookingdatabase.enums.FlightStatus;

import java.time.Duration;
import java.time.OffsetDateTime;

@Entity
@Table(name = "flights", schema = "bookings",
        uniqueConstraints = @UniqueConstraint(columnNames = {"flight_no", "scheduled_departure"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
    private Integer flightId;

    @Column(name = "flight_no", length = 6, nullable = false)
    private String flightNo;

    @Column(name = "scheduled_departure", nullable = false)
    private OffsetDateTime scheduledDeparture;

    @Column(name = "scheduled_arrival", nullable = false)
    private OffsetDateTime scheduledArrival;

    @Column(name = "departure_airport", length = 3, nullable = false)
    private String departureAirportCode;

    @Column(name = "arrival_airport", length = 3, nullable = false)
    private String arrivalAirportCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private FlightStatus status;

    @Column(name = "aircraft_code", length = 3, nullable = false)
    private String aircraftCode;

    @Column(name = "actual_departure")
    private OffsetDateTime actualDeparture;

    @Column(name = "actual_arrival")
    private OffsetDateTime actualArrival;

    @Convert(converter = DurationConverter.class)
    @Column(name = "scheduled_duration")
    private Duration scheduledDuration;

    @Convert(converter = DurationConverter.class)
    @Column(name = "actual_duration")
    private Duration actualDuration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_code", insertable = false, updatable = false)
    private Aircraft aircraft;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departure_airport", referencedColumnName = "airport_code", insertable = false, updatable = false)
    private Airport departureAirport;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "arrival_airport", referencedColumnName = "airport_code", insertable = false, updatable = false)
    private Airport arrivalAirport;

}
