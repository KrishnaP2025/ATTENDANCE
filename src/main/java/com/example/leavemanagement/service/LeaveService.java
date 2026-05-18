package com.example.leavemanagement.service;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repository;

    public LeaveRequest saveLeave(LeaveRequest leaveRequest) {
        return repository.save(leaveRequest);
    }

    public List<LeaveRequest> getAllLeaves() {
        return repository.findAll();
    }

    public LeaveRequest updateStatus(int id, String status) {
        LeaveRequest leave = repository.findById(id).orElse(null);

        if (leave != null) {
            leave.setStatus(status);
            return repository.save(leave);
        }

        return null;
    }
}
