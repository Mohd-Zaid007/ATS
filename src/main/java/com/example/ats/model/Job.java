package com.example.ats.model;

import jakarta.persistence.*;
import lombok.*; 

@Entity
@Getter
@Setter
@Table(name="jobs")
@NoArgsConstructor
@AllArgsConstructor


public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="recruiter_id")
    private User recruiter;
}
