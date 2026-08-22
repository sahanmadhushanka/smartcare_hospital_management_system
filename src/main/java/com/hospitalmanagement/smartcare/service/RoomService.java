package com.hospitalmanagement.smartcare.service;

import com.hospitalmanagement.smartcare.entity.Room;
import com.hospitalmanagement.smartcare.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // all room import
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // 2. Available Rooms
    public List<Room> getAvailableRooms() {
        return roomRepository.findByIsAvailableTrue();
    }

    public List<Room> getRoomsByType(String roomType) {
        return roomRepository.findByRoomType(roomType);
    }

    // 4. ID seach room
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    // 5. new room add
    @Transactional
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    // 6. Room Update
    @Transactional
    public Room updateRoom(Long id, Room roomDetails) {
        Room existingRoom = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with ID: " + id));

        existingRoom.setRoomNumber(roomDetails.getRoomNumber());
        existingRoom.setBedNumber(roomDetails.getBedNumber());
        existingRoom.setRoomType(roomDetails.getRoomType());
        existingRoom.setIsAvailable(roomDetails.getIsAvailable());
        existingRoom.setDailyRate(roomDetails.getDailyRate());

        return roomRepository.save(existingRoom);
    }

    // 7. Room Delete
    @Transactional
    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new RuntimeException("Room not found with ID: " + id);
        }
        roomRepository.deleteById(id);
    }
}