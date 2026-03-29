package com.dev.controller;
import java.util.List;
import com.dev.model.LeaveRequest;
import com.dev.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;  
    
    
    @GetMapping("/apply")
    public String applyLeaveTest() {
        LeaveRequest leave = new LeaveRequest();
        leave.setReason("Medical Leave");
        leave.setEmployeeId(1L);

        leaveService.applyLeave(leave);

        return "Leave applied successfully";
    }  
    
    @GetMapping("/status/{id}/{status}")
    public LeaveRequest updateLeaveStatus(@PathVariable Long id,
                                          @PathVariable String status) {
        return leaveService.updateStatus(id, status);
    }
    
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    @PostMapping
    public LeaveRequest applyLeave(@RequestBody LeaveRequest leaveRequest) {
        return leaveService.applyLeave(leaveRequest);
    }  
    
    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable Long id) {
        leaveService.deleteLeave(id);
        return "Leave deleted successfully";
    }
} 