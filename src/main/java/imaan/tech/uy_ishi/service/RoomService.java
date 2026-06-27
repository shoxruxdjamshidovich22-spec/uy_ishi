package imaan.tech.uy_ishi.service;

import imaan.tech.uy_ishi.dto.RoomResponse;
import imaan.tech.uy_ishi.entity.Room;
import imaan.tech.uy_ishi.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    private final RoomRepository repo;
    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public List<RoomResponse> findAll() {
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : repo.findAll()) {
            result.add(RoomResponse.save(room));
        }
        return result;
    }

    public Optional<RoomResponse> findById(Long id, Room room) {
        return repo.findById(id).map(RoomResponse::save);
    }

    public RoomResponse create(Room room) {
        return RoomResponse.save(repo.save(room));
    }

    public Optional<RoomResponse> update(Long id, Room room) {
        return repo.update(id, room).map(RoomResponse::save);
    }

    public boolean delete(Long id){
        return repo.delete(id);
    }

    public List<RoomResponse> available(){
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : repo.findAll()) {
            if (!room.isBooked()) {
                result.add(RoomResponse.save(room));
            }
        }
        return result;
    }

    public List<RoomResponse> booked(){
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : repo.findAll()){
            if (room.isBooked()){
                result.add(RoomResponse.save(room));
            }
        }
        return result;
    }

    public Optional<RoomResponse> book(Long id) {
        Optional<Room> optional = repo.findById(id);
        if (optional.isEmpty()) {
            return Optional.empty();
        }
        Room room = optional.get();
        if (room.isBooked()) {
            throw new RuntimeException("Room already booked");
        }
        room.setBooked(true);
        repo.update(id, room);
        return Optional.of(RoomResponse.save(room));
    }

    public Optional<RoomResponse> release(Long id) {
        Optional<Room> optional = repo.findById(id);
        if (optional.isEmpty()) {
            return Optional.empty();
        }

        Room room = optional.get();
        if (!room.isBooked()) {
            throw new RuntimeException("Room already available");
        }
        room.setBooked(false);
        repo.update(id, room);
        return Optional.of(RoomResponse.save(room));
    }

    public List<RoomResponse> floor(int floor) {
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : repo.findAll()) {
            if (room.getFloor() == floor) {
                result.add(RoomResponse.save(room));
            }
        }
        return result;
    }

    public List<RoomResponse> type(String type) {
        List<RoomResponse> result = new ArrayList<>();
        for (Room room : repo.findAll()) {
            if (room.getType().equalsIgnoreCase(type)) {
                result.add(RoomResponse.save(room));
            }
        }
        return result;
    }
}
