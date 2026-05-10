package com.Priti.jobtracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:3000")
public class JobApplicationController {

    @Autowired
    private JobApplicationRepository repository;


    @GetMapping
    public List<JobApplication> getAll() {
        return repository.findAll();
    }


    @PostMapping
    public JobApplication create(@RequestBody JobApplication job) {
        return repository.save(job);
    }


    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id,
                                 @RequestBody JobApplication job) {
        job.setId(id);
        return repository.save(job);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
