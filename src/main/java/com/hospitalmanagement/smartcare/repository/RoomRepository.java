package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    // දැනට පවතින ලබාගත හැකි (Available) සියලුම Rooms සෙවීම
    List<Room> findByIsAvailableTrue();

    // Room Number එක අනුව Room එකක් සෙවීම
    Optional<Room> findByRoomNumber(String roomNumber);

    // Room Type එක අනුව Rooms ලබා ගැනීම (General Ward, Private Room, ICU)
    List<Room> findByRoomType(String roomType);

    // Specific Room Type එකකින් දැනට Available ඇති Rooms සෙවීම
    List<Room> findByRoomTypeAndIsAvailableTrue(String roomType);
}