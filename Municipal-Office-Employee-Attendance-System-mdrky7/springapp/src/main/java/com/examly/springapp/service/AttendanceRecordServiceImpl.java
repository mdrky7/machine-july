package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.AttendanceRecord;

public interface AttendanceRecordServiceImpl {
    public AttendanceRecord addAttendanceRecord(AttendanceRecord attendanceRecord);
    public List<AttendanceRecord> getAllAttendanceRecord();
}

