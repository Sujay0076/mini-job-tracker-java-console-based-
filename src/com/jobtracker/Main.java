package com.jobtracker;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.jobtracker.dto.JobDTO;
import com.jobtracker.dtoImpl.JobDTOImpl;
import com.jobtracker.model.Job;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		JobDTO dto = new JobDTOImpl();
		
		while(true) {
			System.out.println("===MINI JOB TRACKER ===");
			System.out.println("1. Insert Job: ");
			System.out.println("2. Update Job: ");
			System.out.println("3. Get All jobs: ");
			System.out.println("4. Get Job By Id: ");
			System.out.println("5. Delete Job: ");
			System.out.println("6. Filter By Job Status: ");
			System.out.println("7. Exit ");
			System.out.println("=======================");
			
			int choice = sc.nextInt();
			
			switch(choice) {
				case 1:
					sc.nextLine();
					System.out.println("Enter the company name: ");
					String company = sc.nextLine();
					System.out.println("Enter the Role: ");
					String role = sc.nextLine();
					System.out.println("Enter the status (APPLIED): ");
					String status = sc.nextLine();
					if (!status.equals("APPLIED") && 
						    !status.equals("INTERVIEW") && 
						    !status.equals("REJECTED") && 
						    !status.equals("OFFER")) {
						    
						    System.out.println("Invalid status! Use APPLIED/INTERVIEW/REJECTED/OFFER");
						    break;
						}
					LocalDate date = LocalDate.now();
					Job job = new Job(company,role,status,date);
					job= dto.insertJob(job);
					System.out.println("You are Successfully Inserted Job These are the details = "+job);
					
					System.out.println("-------------------------");
					break;
				case 2:
					System.out.println("Enter the job id: ");
					int id = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter the updated company name: ");
					String updateCompany = sc.nextLine();
					System.out.println("Enter the updated role: ");
					String updateRole = sc.nextLine();
					System.out.println("Enter the updated status (INTERVIEW/REJECTED/OFFER): ");
					String updateStatus = sc.nextLine();
					if (!updateStatus.equals("APPLIED") && 
						    !updateStatus.equals("INTERVIEW") && 
						    !updateStatus.equals("REJECTED") && 
						    !updateStatus.equals("OFFER")) {
						    
						    System.out.println("Invalid status! Use APPLIED/INTERVIEW/REJECTED/OFFER");
						    break;
						}
					LocalDate updateDate = LocalDate.now();
					Job updatedJob = new Job(id,updateCompany,updateRole,updateStatus,updateDate);
					 updatedJob= dto.updateJob(updatedJob);
					 System.out.println("These are the updated details of your job = "+updatedJob);
					 
					 System.out.println("-------------------------");
					break;
				case 3:
					System.out.println("Loading Jobs...");
					List<Job> jobs = dto.getAllJobs();
					int i = 1;
					for(Job j: jobs) {
						System.out.println(i++ +" . "+j);
					}
					System.out.println("Jobs loaded successfully..");
					
					System.out.println("-------------------------");
					break;
				case 4:
					System.out.println("Enter the job id here: ");
					int job_id = sc.nextInt();
					Job jobById = dto.getJobById(job_id);
					if(jobById != null) {
						System.out.println("Got the Job Here it is = "+jobById);
					} else {
					    System.out.println("Job not found!");
					}
					System.out.println("-------------------------");
					break;
				case 5:
					System.out.println("Enter the job id you want to delete: ");
					int jobId = sc.nextInt();
					dto.deleteJob(jobId);
					System.out.println("job deletion successful..");
					System.out.println("-------------------------");
					break;
				case 6:
					sc.nextLine();
					System.out.println("Enter the status for filter the result (APPLIED/INTERVIEW): ");
					String filterStatus = sc.nextLine();
					List<Job> filteredJobs =dto.filterJobByStatus(filterStatus);
					if(filteredJobs.isEmpty()) {
					    System.out.println("No jobs found for this status");
					    break;
					}
					int j=1;
					for(Job fj : filteredJobs) {
						System.out.println(j+++" . "+fj);
					}
					System.out.println("-------------------------");
					break;
				case 7:
					System.out.println("Exiting...");
					System.out.println("-------------------------");
					return;
				default:
					System.out.println("Invalid Input...");
					System.out.println("-------------------------");
			}
		}
	}

}
