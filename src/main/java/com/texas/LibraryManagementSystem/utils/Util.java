package com.texas.LibraryManagementSystem.utils;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

import com.texas.LibraryManagementSystem.Model.Issue;
import com.texas.LibraryManagementSystem.Model.User;
import com.texas.LibraryManagementSystem.Service.EmailService;
import com.texas.LibraryManagementSystem.repositiory.IssueRepository;
import com.texas.LibraryManagementSystem.repositiory.UserRepo;

import jakarta.annotation.PostConstruct;

@Component
public class Util {

	@Autowired
	private IssueRepository issueRepository;

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private IssueRepository issueRepo;

	@Autowired
	private EmailService emailSe;

	@Scheduled(cron = "0 10 03 * * ?")
	public void emailFinedNotification() {
		System.out.println("execute it on time");
		List<Issue> issue = issueRepo.findAllByBookStatus("FINED");
		
		for (Issue issues : issue) {
			String toemail = issues.getMember().getEmail();
			System.out.println(toemail);
			String subject = "Texas Library Notification";
			String text = "Dear," + issues.getMember().getFirstName() + issues.getMember().getLastName()+ ",\n\n"
					+ "This is a reminder that you have a fine for the book titled \"" + issues.getBook().getBook_title()
					+ "\" by " + issues.getBook().getBook_author() 
					+ "\"fined Amount "+ issues.getFineAmount()+".\n"
					+ "Please return the book as soon as possible to avoid further fines.\n\n"
					+ "Thank you,\nLibrary Management System";
			emailSe.sendSimpleMessage(toemail, subject, text);
		}

	}

	@Scheduled(cron = "0 09 03 * * ?")
	public void checkBooksFined() {
		System.out.println("execute checkBooksFined");
		LocalDate currentDate = LocalDate.now();

		List<Issue> issueList = issueRepository.findAll();
		if (!issueList.isEmpty()) {
			for (Issue issue : issueList) {
				if (currentDate.isAfter(issue.getReturn_date())) {
					issue.setBookStatus("FINED");
					issueRepository.save(issue);
				}
			}
		}
	}

	@Scheduled(cron = "0 10 03 * * ?")
	public void fineCalculation() {
		System.out.println("execute fined calculation");
		LocalDate currentDate = LocalDate.now();
		List<Issue> issueList = issueRepository.findAllByBookStatus("FINED");
		if (!issueList.isEmpty()) {
			for (Issue issue : issueList) {
				long daysBetween = ChronoUnit.DAYS.between(issue.getReturn_date(), currentDate);
				issue.setFineAmount(daysBetween * 10.0);
				issueRepository.save(issue);
			}
		}

	}

	@PostConstruct
	public void createDefaultAdmin() {
		if (userRepo.findByUsername("admin") == null) {
			User admin = new User();
			admin.setUsername("admin");
			admin.setEmail("admin@gmail.com");
			admin.setFirst_name("Bishwas");
			admin.setLast_name("KC");
			admin.setPassword(DigestUtils.md5DigestAsHex("admin123".getBytes()));
			admin.setRole("ADMIN");
			admin.setStatus(true);
			userRepo.save(admin);
		}
	}

}
