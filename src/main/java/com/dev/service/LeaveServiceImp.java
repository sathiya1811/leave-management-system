package com.dev.service;
import com.dev.model.LeaveRequest;
import com.dev.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveServiceImp implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;


    @Override
    public LeaveRequest applyLeave(LeaveRequest leaveRequest) {
        leaveRequest.setStatus("PENDING");
        return leaveRepository.save(leaveRequest);
    }

    @Override
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

  
    @Override
    public LeaveRequest updateStatus(Long id, String status) {

        LeaveRequest leave = leaveRepository.findById(id).orElseThrow();


        if (!leave.getStatus().equals("PENDING")) {
            throw new RuntimeException("Leave already processed!");
        }

        if (!status.equals("APPROVED") && !status.equals("REJECTED")) {
            throw new RuntimeException("Invalid status!");
        }

        leave.setStatus(status);

        return leaveRepository.save(leave);
    } 
    @Override
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }
}