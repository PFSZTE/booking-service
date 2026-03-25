package hu.szte.booking_service.entity;

import hu.szte.common_service.dto.FlightDto;
import hu.szte.common_service.dto.UserDto;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "booking", schema = "booking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID flightId;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Boolean checkIn;

    @Column(nullable = false)
    private BigDecimal extraPrice;

    @Transient
    private FlightDto flight;

    @Transient
    private UserDto user;
}