package com.example.Employee_Leave_Management_System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Employee_Leave_Management_System.entity.Employee;
import com.example.Employee_Leave_Management_System.entity.Leave;
import com.example.Employee_Leave_Management_System.repository.EmployeeRepository;
import com.example.Employee_Leave_Management_System.repository.LeaveRepository;

@Service
public class LeaveService {

	@Autowired
	private LeaveRepository leaveRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	public Leave applyLeave(Leave leave, Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee Not Found"));

		leave.setEmployee(employee);

		leave.setStatus("PENDING");
		return leaveRepository.save(leave);
	}

	public List<Leave> getAllLeaves() {
		return leaveRepository.findAll();
	}

	public Leave getLeaveById(Long id) {
		return leaveRepository.findById(id).orElse(null);
	}

	public Leave approveLeave(Long id) {

		Leave leave = leaveRepository.findById(id).orElse(null);

		if (leave != null) {
			leave.setStatus("APPROVED");
			return leaveRepository.save(leave);
		}

		return null;
	}

	public Leave rejectLeave(Long id) {

		Leave leave = leaveRepository.findById(id).orElse(null);

		if (leave != null) {
			leave.setStatus("REJECTED");
			return leaveRepository.save(leave);
		}

		return null;
	}

	public void deleteLeave(Long id) {
		leaveRepository.deleteById(id);
	}
}
