package com.edbrew.spring_bood_rest.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.edbrew.spring_bood_rest.Model.JobPost;
import com.edbrew.spring_bood_rest.Repo.JobRepo;
import com.edbrew.spring_bood_rest.Service.JobService;

@RestController
@CrossOrigin(origins= "http://localhost:3000")
public class JobRestController {

    private final JobRepo jobRepo;
    private JobService service;

    public JobRestController(JobRepo jobRepo,JobService service) {
        this.jobRepo = jobRepo;
        this.service=service;
    }
    @GetMapping(path="/jobPost",produces={"application/json"})
    public List<JobPost> getAllJob() {
    	return service.getAllJobs();
    }

    @GetMapping("/jobPost/{postId}")
	public JobPost getJob(@PathVariable int postId) {
		return service.getJob(postId);
	}
    
    @PostMapping(path="/jobPost",consumes= {"application/json"})
    public JobPost addJob(@RequestBody JobPost jobPost) {
    	service.addJobPost(jobPost);
    	return jobPost;
    }
    
    @PutMapping("/jobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost) {
    	jobRepo.updateJob(jobPost);
    	return service.getJob(jobPost.getPostId());
    }
    
    @DeleteMapping("/jobPost/{postId}")
    public String deleteJob(@PathVariable int postId) {
    	service.deleteJob(postId);
    	return "Deleted";
    }
}
