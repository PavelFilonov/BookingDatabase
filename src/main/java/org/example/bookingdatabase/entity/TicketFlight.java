package org.example.bookingdatabase.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookingdatabase.enums.FareConditions;

import java.math.BigDecimal;

@Entity
@Table(name = "ticket_flights", schema = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketFlight {

    @EmbeddedId
    private TicketFlightId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ticketNo")
    @JoinColumn(name = "ticket_no", referencedColumnName = "ticket_no")
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("flightId")
    @JoinColumn(name = "flight_id", referencedColumnName = "flight_id")
    private Flight flight;

    @Enumerated(EnumType.STRING)
    @Column(name = "fare_conditions", nullable = false, length = 10)
    private FareConditions fareConditions;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

}
