package com.pms.attendanceservice;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;

   
    @Column(nullable = false)
    private String employeeId;

    @Column(nullable = false)
    private LocalDateTime checkInTime;

    @Column(nullable = true)
    private LocalDateTime checkOutTime;

	public void setEmployeeId(String employeeId) {
		this.employeeId=employeeId;
	}

	public void setCheckInTime(LocalDateTime now) {
		this.checkInTime=now;
		
	}

	public void setCheckOutTime(LocalDateTime now) {
		this.checkOutTime=now;
	}

}
