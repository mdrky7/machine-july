package com.examly.springapp.service;

import java.time.LocalDate;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.DailyAttendanceSummary;

public interface DailyAttendanceSummaryServiceImpl {
    public DailyAttendanceSummary createDailyAttendanceSummary(DailyAttendanceSummary dailyAttendanceSummary);
    public Page<DailyAttendanceSummary> getByEmployeeCode(Long empId, int page, int size);
    public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(String employeeCode, LocalDate startDate, LocalDate endDate, int page, int size);
}

