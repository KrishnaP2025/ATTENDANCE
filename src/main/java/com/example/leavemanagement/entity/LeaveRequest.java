package com.example.leavemanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String employeeName;
    private String leaveType;
    private Date startDate;
    private Date endDate;
    private String reason;
    private String status;
}
