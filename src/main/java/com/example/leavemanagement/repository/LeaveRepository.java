package com.example.leavemanagement.repository;

import com.example.leavemanagement.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Integer> {
}
