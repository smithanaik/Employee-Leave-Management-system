package com.example.Employee_Leave_Management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employee_Leave_Management_System.entity.Leave;
import com.example.Employee_Leave_Management_System.service.LeaveService;

@RestController
@RequestMapping("/leave")
public class LeaveController {

	@Autowired
	private LeaveService leaveService;

	@PostMapping("/apply/{id}")
	public Leave applyLeave(@RequestBody Leave leave, @PathVariable("id") Long id) {
		return leaveService.applyLeave(leave, id);
	}

	@GetMapping("/all")
	public List<Leave> getAllLeaves() {
		return leaveService.getAllLeaves();
	}

	@GetMapping("/{id}")
	public Leave getLeaveById(@PathVariable("id") Long id) {
		return leaveService.getLeaveById(id);
	}

	@PutMapping("/approve/{id}")
	public Leave approveLeave(@PathVariable("id") Long id) {
		return leaveService.approveLeave(id);
	}

	@PutMapping("/reject/{id}")
	public Leave rejectLeave(@PathVariable("id") Long id) {
		return leaveService.rejectLeave(id);
	}

	@DeleteMapping("/{id}")
	public String deleteLeave(@PathVariable("id") Long id) {

		leaveService.deleteLeave(id);

		return "Leave Deleted Successfully";
	}
}
