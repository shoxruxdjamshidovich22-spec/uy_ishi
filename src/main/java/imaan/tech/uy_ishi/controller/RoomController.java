package imaan.tech.uy_ishi.controller;

import imaan.tech.uy_ishi.dto.RoomResponse;
import imaan.tech.uy_ishi.entity.Room;
import imaan.tech.uy_ishi.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController{
    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoomResponse> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable Long id,@RequestBody Room room) {
        return service.findById(id,room)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Room not found"));
    }

    @PostMapping
    public ResponseEntity<RoomResponse> create(@RequestBody Room room) {
        return ResponseEntity.status(201).body(service.create(room));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Room room) {
        return service.update(id, room)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Room not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        if (!service.delete(id)) {
            return ResponseEntity.status(404).body("Room not found");
        }
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/available")
    public List<RoomResponse> available() {
        return service.available();
    }

    @GetMapping("/booked")
    public List<RoomResponse> booked() {
        return service.booked();
    }

    @PutMapping("/{id}/book")
    public ResponseEntity<Object> book(@PathVariable Long id) {
        try {
            return service.book(id)
                    .<ResponseEntity<Object>>map(ResponseEntity::ok)
                    .orElse(ResponseEntity.status(404).body("Room not found"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/release")
    public ResponseEntity<Object> release(@PathVariable Long id) {
        try {
            return service.release(id)
                    .<ResponseEntity<Object>>map(ResponseEntity::ok)
                    .orElse(ResponseEntity.status(404).body("Room not found"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/floor/{floor}")
    public List<RoomResponse> floor(@PathVariable int floor) {
        return service.floor(floor);
    }

    @GetMapping("/type/{type}")
    public List<RoomResponse> type(@PathVariable String type) {
        return service.type(type);
    }
}
