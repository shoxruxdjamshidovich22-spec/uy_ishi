package imaan.tech.uy_ishi.repository;

import imaan.tech.uy_ishi.entity.Room;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static imaan.tech.uy_ishi.dto.RoomResponse.save;

@Repository
public class RoomRepository {

    private final List<Room> rooms = new ArrayList<>();
    private Long id = 1L;

    public RoomRepository() {
        save(new Room(null,"101","Standard",80,1,2,false));
        save(new Room(null,"102","Deluxe",120,2,3,true));
        save(new Room(null,"103","Suite",200,3,4,false));
        save(new Room(null,"104","Standard",90,1,2,true));
        save(new Room(null,"105","Deluxe",150,2,3,false));
    }

    public List<Room> findAll() {
        return rooms;
    }

    public Optional<Room> findById(Long roomId) {
        return rooms.stream().filter(r -> r.getId().equals(roomId)).findFirst();
    }

    public Room save(Room room) {
        room.setId(id++);
        rooms.add(room);
        return room;
    }

    public Optional<Room> update(Long roomId, Room room) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getId().equals(roomId)) {
                room.setId(roomId);
                rooms.set(i, room);
                return Optional.of(room);
            }
        }
        return Optional.empty();
    }

    public boolean delete(Long roomId) {
        return rooms.removeIf(r -> r.getId().equals(roomId));
    }
}
