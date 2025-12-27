/*package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class DailyAttendanceSummaryController {
    
}*/
package com.examly.springapp.controller;


import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import com.examly.springapp.service.DailyAttendanceSummaryService;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {
    //  @PostMapping
    //  public String createDailyAttendanceSummary(){
    //      return "Daily Attendance Summary Created";
    //  }

    @Autowired
    private DailyAttendanceSummaryService repository;

    @PostMapping("/create")
    public ResponseEntity<DailyAttendanceSummary>createDailyAttendanceSummary(
        @RequestBody DailyAttendanceSummary summary){
            DailyAttendanceSummary saved=repository.createDailyAttendanceSummary(summary);
            return ResponseEntity.ok(saved);
        }

    @GetMapping("/employee/{id}")
    public ResponseEntity<Page<DailyAttendanceSummary>>getSummaryByEmployeeId(
        @PathVariable Long id,
        @RequestParam int page,
        @RequestParam int size){
            Page<DailyAttendanceSummary>result=repository.getSummaryByEmployeeId(id,page,size);
            return ResponseEntity.ok(result);
        }
        @GetMapping("/employee/code/{empCode}")
        public ResponseEntity<Page<DailyAttendanceSummary>>getSummaryByEmpCode(
            @PathVariable String empCode,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam int page,
            @RequestParam int size){
                Page<DailyAttendanceSummary>result=repository.getSummaryByEmpCode(empCode, startDate, endDate, page, size);
                return ResponseEntity.ok(result);

            }
}
