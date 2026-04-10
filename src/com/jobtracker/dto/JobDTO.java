package com.jobtracker.dto;

import java.util.List;

import com.jobtracker.model.Job;

public interface JobDTO {
	public List<Job> getAllJobs();
	public Job insertJob(Job job);
	public Job getJobById(int id);
	public void deleteJob(int id);
	public Job updateJob(Job job);
	public List<Job> filterJobByStatus(String status);
}
