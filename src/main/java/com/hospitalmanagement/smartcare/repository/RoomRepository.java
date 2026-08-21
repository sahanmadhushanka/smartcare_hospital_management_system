package com.hospitalmanagement.smartcare.repository;

import com.hospitalmanagement.smartcare.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByIsAvailableTrue();

    Optional<Room> findByRoomNumber(String roomNumber);

    List<Room> findByRoomType(String roomType);

    List<Room> findByRoomTypeAndIsAvailableTrue(String roomType);
}