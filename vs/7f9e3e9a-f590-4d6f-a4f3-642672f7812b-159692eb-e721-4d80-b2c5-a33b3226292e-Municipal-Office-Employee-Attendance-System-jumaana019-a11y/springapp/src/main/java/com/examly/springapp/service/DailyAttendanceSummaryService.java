package com.examly.springapp.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;

@Service
public class DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;


    public DailyAttendanceSummary createDailyAttendanceSummary(
         DailyAttendanceSummary summary){
            DailyAttendanceSummary saved=repository.save(summary);
            return saved;
        }


    public Page<DailyAttendanceSummary> getSummaryByEmployeeId(
         Long id,
         int page,
         int size){
            Pageable pageable=PageRequest.of(page,size);
            Page<DailyAttendanceSummary>result=repository.findAll(pageable);
            return result;
        }
        
        public Page<DailyAttendanceSummary>getSummaryByEmpCode(
             String empCode,
             String startDate,
             String endDate,
             int page,
             int size){
                Pageable pageable=PageRequest.of(page,size);
                Page<DailyAttendanceSummary>result=repository.findByEmployeeCodeAndDateBetween(
                    empCode,
                    LocalDate.parse(startDate),
                    LocalDate.parse(endDate),
                    pageable
                );
                return result;

            }

}

