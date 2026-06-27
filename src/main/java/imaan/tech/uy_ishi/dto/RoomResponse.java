package imaan.tech.uy_ishi.dto;

import imaan.tech.uy_ishi.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomResponse {
    private Long id;
    private String roomNumber;
    private String type;
    private double pricePerNight;
    private int floor;
    private boolean booked;

    public static RoomResponse save(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getType(),
                room.getPricePerNight(),
                room.getFloor(),
                room.isBooked()
        );
    }
}
