package org.example.bookingdatabase.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatId implements Serializable {

    @Column(name = "aircraft_code", length = 3)
    private String aircraftCode;

    @Column(name = "seat_no", length = 4)
    private String seatNo;

}
