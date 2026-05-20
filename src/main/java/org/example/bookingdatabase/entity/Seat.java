package org.example.bookingdatabase.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.bookingdatabase.enums.FareConditions;

@Entity
@Table(name = "seats", schema = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {

    @EmbeddedId
    private SeatId id;

    @Enumerated(EnumType.STRING)
    @Column(name = "fare_conditions", nullable = false, length = 10)
    private FareConditions fareConditions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_code", insertable = false, updatable = false)
    private Aircraft aircraft;

}
