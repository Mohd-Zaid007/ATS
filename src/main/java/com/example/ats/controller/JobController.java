package com.example.ats.controller;
import com.example.ats.dto.*;
import com.example.ats.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;
    @PostMapping
    public ResponseEntity<JobResponseDTO> createjob(@Valid @RequestBody JobRequestDTO request){
        JobResponseDTO createdJob=jobService.createJob(request);
        return new ResponseEntity<>(createdJob,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<JobResponseDTO>> getAllJobs(){
        return ResponseEntity.ok(jobService.getAllJobs());
    }
}
