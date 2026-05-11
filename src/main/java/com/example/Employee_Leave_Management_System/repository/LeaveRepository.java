package com.example.Employee_Leave_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Employee_Leave_Management_System.entity.Leave;

public interface LeaveRepository extends JpaRepository<Leave, Long> {

}
