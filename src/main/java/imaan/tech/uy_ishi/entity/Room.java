package imaan.tech.uy_ishi.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Room {
    private Long id;
    private String roomNumber;
    private String type;
    private double pricePerNight;
    private int floor;
    private int capacity;
    private boolean booked;

}

