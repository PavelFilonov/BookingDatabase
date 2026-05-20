package org.example.bookingdatabase.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "boarding_passes", schema = "bookings",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"flight_id", "boarding_no"}),
                @UniqueConstraint(columnNames = {"flight_id", "seat_no"})
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardingPass {

    @EmbeddedId
    private BoardingPassId id;

    @MapsId("ticketNo")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_no", insertable = false, updatable = false)
    private Ticket ticket;

    @MapsId("flightId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", insertable = false, updatable = false)
    private Flight flight;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", nullable = false, length = 4)
    private String seatNo;

}
