package com.texas.LibraryManagementSystem.Implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.Service.EmailService;

@Service
public class EmailImplementation implements EmailService {

	@Autowired
	private JavaMailSender javaMailSender;

	@Override
	public void sendSimpleMessage(String toemail, String subject, String text) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setFrom("bishwaskc777@gmail.com");
			message.setTo(toemail);
			message.setSubject(subject);
			message.setText(text);
			javaMailSender.send(message);
			System.out.println("sucessfullly send email");

		} catch (MailAuthenticationException e) {
			System.out.println("Authentication failed while sending email: {}" + e.getMessage());
		} catch (Exception e) {
			System.out.println("An error occurred while sending email: {}" + e.getMessage());
		}

	}

}
