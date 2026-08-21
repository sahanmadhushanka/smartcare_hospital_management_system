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

    // 1. සියලුම Rooms ලබා ගැනීම
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    // 2. Available Rooms ලබා ගැනීම
    public List<Room> getAvailableRooms() {
        return roomRepository.findByIsAvailableTrue();
    }

    // 3. Room Type එක අනුව Rooms ලබා ගැනීම (ICU, Private Room, General Ward)
    public List<Room> getRoomsByType(String roomType) {
        return roomRepository.findByRoomType(roomType);
    }

    // 4. ID එක අනුව Room සොයා ගැනීම
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    // 5. අලුත් Room එකක් Save කිරීම
    @Transactional
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    // 6. Room එකක තොරතුරු Update කිරීම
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

    // 7. Room එකක් Delete කිරීම
    @Transactional
    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new RuntimeException("Room not found with ID: " + id);
        }
        roomRepository.deleteById(id);
    }
}