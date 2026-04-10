package com.jobtracker.model;

import java.time.LocalDate;

public class Job {
	private int id;
	private String company;
	private String role;
	private String status;
	private LocalDate applied_date;
	public Job(int id, String company, String role, String status, LocalDate applied_date) {
		super();
		this.id = id;
		this.company = company;
		this.role = role;
		this.status = status;
		this.applied_date = applied_date;
	}
	public Job(String company, String role, String status, LocalDate applied_date) {
		super();
		this.company = company;
		this.role = role;
		this.status = status;
		this.applied_date = applied_date;
	}
	public Job() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDate getApplied_date() {
		return applied_date;
	}
	public void setApplied_date(LocalDate applied_date) {
		this.applied_date = applied_date;
	}
	@Override
	public String toString() {
		return "Job [id=" + id + ", company=" + company + ", role=" + role + ", status=" + status + ", applied_date="
				+ applied_date + "]";
	}
	public Job(String company, String role, String status) {
		super();
		this.company = company;
		this.role = role;
		this.status = status;
	}

	
	
	
	
	

}
