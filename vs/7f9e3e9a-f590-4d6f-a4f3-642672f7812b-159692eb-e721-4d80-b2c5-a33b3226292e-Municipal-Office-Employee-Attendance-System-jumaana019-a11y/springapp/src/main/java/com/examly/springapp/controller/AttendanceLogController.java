package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import com.examly.springapp.service.AttendanceLogService;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {
    @Autowired
    private AttendanceLogService attendanceLogService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AttendanceLog addAttendance(@RequestBody AttendanceLog log){
        return attendanceLogService.addAttendance(log);
    }
    @PutMapping("/{id}")
    public AttendanceLog updateAttendance(@PathVariable Long id,@RequestBody AttendanceLog updated){
        AttendanceLog log=attendanceLogService.updateAttendance(id, updated);
        if(log!=null){
            return log;
        }
        return null;
    }
    @GetMapping
    public List<AttendanceLog>getAllAttendanceLogs(){
        return attendanceLogService.getAllAttendanceLogs();
    }
}
