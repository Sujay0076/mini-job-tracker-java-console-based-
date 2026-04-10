package com.jobtracker.dtoImpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jobtracker.connection.DBConnection;
import com.jobtracker.dto.JobDTO;
import com.jobtracker.model.Job;

public class JobDTOImpl implements JobDTO{
	DBConnection  dbCon = new DBConnection();
	Connection con = dbCon.getConnection();
	
	@Override
	public void deleteJob(int id) {
		final String DELETE_QUERY = "delete from jobs where id=?";
		try {
			PreparedStatement ps= con.prepareStatement(DELETE_QUERY);
			ps.setInt(1, id);
			 int res = ps.executeUpdate();
			 if(res != 0) {
				 System.out.println("Deleted Successfully!..");
			 }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public List<Job> getAllJobs() {
		List<Job> jobs = new ArrayList<>();
		final String SELECT_QUERY = "select * from jobs";
		try {
			Statement st = con.createStatement();
			 ResultSet res= st.executeQuery(SELECT_QUERY);
			 while(res.next()) {
				Job job= new Job(res.getInt("id"),res.getString("company"),res.getString("role"),res.getString("status"),(res.getDate("applied_date").toLocalDate()));
				jobs.add(job);
			 }
			 return jobs;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return jobs;
	}@Override
	public Job getJobById(int id) {
		final String SELECT_QUERY_BY_ID = "select * from jobs where id=?";
		Job job = new Job();
		try {
			PreparedStatement ps = con.prepareStatement(SELECT_QUERY_BY_ID);
			ps.setInt(1, id);
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				 job = new Job(res.getInt("id"),res.getString("company"),res.getString("role"),res.getString("status"), res.getDate("applied_date").toLocalDate());
				return job;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return job;
	}@Override
	public Job insertJob(Job job) {
		final String INSERT_QUERY = "insert into jobs(company,role,status,applied_date) values(?,?,?,?)";
		try {
			PreparedStatement ps = con.prepareStatement(INSERT_QUERY,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, job.getCompany());
			ps.setString(2, job.getRole());
			ps.setString(3, job.getStatus());
			ps.setDate(4, java.sql.Date.valueOf(job.getApplied_date()));
			int rows = ps.executeUpdate();

			if (rows > 0) {
			    ResultSet res = ps.getGeneratedKeys();
			    if (res.next()) {
			        int id = res.getInt(1);
			        return getJobById(id);
			    }
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public Job updateJob(Job job) {
		final String UPDATE_QUERY = "update jobs set company= ?,role=?,status =?,applied_date =? where id =?";
		try {
			PreparedStatement ps = con.prepareStatement(UPDATE_QUERY);
			ps.setString(1, job.getCompany());
			ps.setString(2, job.getRole());
			ps.setString(3, job.getStatus());
			ps.setDate(4, java.sql.Date.valueOf(job.getApplied_date()));
			ps.setInt(5, job.getId());
			
			int rows = ps.executeUpdate();
			if (rows > 0) {
			    return getJobById(job.getId());
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public List<Job> filterJobByStatus(String status) {
		final String SELECT_QUERY = "select * from jobs where status=?";
		List<Job> jobs = new ArrayList<>();
		try {
			PreparedStatement ps = con.prepareStatement(SELECT_QUERY);
			ps.setString(1, status);
			ResultSet res = ps.executeQuery();
			while(res.next()) {
				jobs.add(new Job(res.getInt("id"),res.getString("company"),res.getString("role"),res.getString("status"), res.getDate("applied_date").toLocalDate()));
			}
			return jobs;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return jobs;
	}
}
