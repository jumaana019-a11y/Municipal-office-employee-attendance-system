package com.examly.springapp.service;

import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;


public interface AttendanceLogService  {
     AttendanceLog addAttendance(AttendanceLog log);
     AttendanceLog updateAttendance( Long id, AttendanceLog updated);
     List<AttendanceLog>getAllAttendanceLogs();


    
}
