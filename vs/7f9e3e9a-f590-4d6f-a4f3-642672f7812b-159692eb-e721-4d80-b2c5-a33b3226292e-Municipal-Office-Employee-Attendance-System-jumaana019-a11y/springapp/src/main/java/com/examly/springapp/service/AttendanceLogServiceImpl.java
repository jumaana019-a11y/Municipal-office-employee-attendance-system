package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {
    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    
    
    public AttendanceLog addAttendance( AttendanceLog log){
        return attendanceLogRepository.save(log);
    }
    
    public AttendanceLog updateAttendance( Long id, AttendanceLog updated){
        AttendanceLog log=attendanceLogRepository.findById(id).orElse(null);
        if(log!=null){
            log.setEmployeeCode(updated.getEmployeeCode());
            log.setDate(updated.getDate());
            log.setCheckInTime(updated.getCheckInTime());
            log.setCheckOutTime(updated.getCheckOutTime());
            return attendanceLogRepository.save(log);
        }
        return null;
    }
    
    public List<AttendanceLog>getAllAttendanceLogs(){
        return attendanceLogRepository.findAll();
    }
    
}
