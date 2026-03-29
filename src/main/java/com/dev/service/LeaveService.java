package com.dev.service;
import java.util.List;

import com.dev.model.LeaveRequest;

public interface LeaveService {
    LeaveRequest applyLeave(LeaveRequest leaveRequest);
    List<LeaveRequest> getAllLeaves(); 
    
    void deleteLeave(Long id); 
    
    public LeaveRequest updateStatus(Long id, String status); 
}  


