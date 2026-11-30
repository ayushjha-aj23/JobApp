package com.JobApp.job;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

//    @GetMapping("/jobs/home")
//    We can also use @RequestMapping instead of GetMapping over here
//    @RequestMapping(value = "/jobs/home", method = RequestMethod.GET)
    @GetMapping("/home")
    public ResponseEntity<String> home(){
        return new ResponseEntity<>("In Jobs Home", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllJobs(){
        List<Job> jobs = jobService.getAllJobs();

        if (jobs.isEmpty()) return new ResponseEntity<>("No Jobs Found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(jobs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id){
        Job job = jobService.getJobById(id);
        if(job!=null) return new ResponseEntity<>(job, HttpStatus.OK);

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job Added Successfully", HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJob(@PathVariable Long id,@RequestBody Job updatedJob){
        boolean updated = jobService.updateJobById(id,updatedJob);
        if(updated){
            return new ResponseEntity<>("Job Updated Successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean deleted = jobService.deleteJobById(id);
        if(deleted) return new ResponseEntity<>("Job Deleted Successfully", HttpStatus.OK);

        return new ResponseEntity<>("Job Not Found", HttpStatus.NOT_FOUND);
    }
}

