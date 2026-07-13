package com.example.ats.service;

import lombok.RequiredArgsConstructor;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.example.ats.dto.JobRequestDTO;
import com.example.ats.repository.JobRepository;
import com.example.ats.repository.UserRepository;
import com.example.ats.dto.JobResponseDTO;
import com.example.ats.exception.ResourceNotFoundException;
import com.example.ats.model.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    public JobResponseDTO createJob(JobRequestDTO request){

        User recruiter = userRepository.findById(request.recruiterId())
        .orElseThrow(() -> new ResourceNotFoundException("Recruiter with ID " + request.recruiterId() + " not found"));
        Job job=new Job();
        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setRecruiter(recruiter);

        Job savedJob=jobRepository.save(job);
        notificationService.sendJobAlerts(savedJob.getTitle());

        return new JobResponseDTO(
            savedJob.getId(),
            savedJob.getTitle(),
            savedJob.getDescription(),
            savedJob.getRecruiter().getName()
        );
    }
    public List<JobResponseDTO> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(job -> new JobResponseDTO(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getRecruiter().getName()
                ))
                .collect(Collectors.toList());
    }
}
