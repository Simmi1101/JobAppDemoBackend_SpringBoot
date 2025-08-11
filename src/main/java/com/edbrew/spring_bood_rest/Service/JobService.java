package com.edbrew.spring_bood_rest.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edbrew.spring_bood_rest.Model.JobPost;
import com.edbrew.spring_bood_rest.Repo.JobRepo;

@Service
public class JobService {
	@Autowired
	public JobRepo repo;

	// method to return all JobPosts
	public List<JobPost> getAllJobs() {
		return repo.getAllJobs();

	}

	// ***************************************************************************
	
	// method to add a jobPost
	public void addJobPost(JobPost jobPost) {
		repo.addJobPost(jobPost);

	}

	public JobPost getJob(int postId) {

		return repo.getJob(postId);
	}

	public void deleteJob(int postId) {
		repo.deleteJob(postId);
	}

	

}