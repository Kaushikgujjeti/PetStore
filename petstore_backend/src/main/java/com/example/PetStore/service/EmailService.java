package com.example.PetStore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender; // Not just MailSender  
	
	
	@Async
	public void sendEmail(String toemail, String subject, String msg) {
		SimpleMailMessage mailmessage = new SimpleMailMessage();
	    mailmessage.setTo(toemail);
	    mailmessage.setFrom("kaushikgujjeti6@gmail.com");
	    mailmessage.setSubject(subject);
	    mailmessage.setText(msg);

	    mailSender.send(mailmessage);
	}

	

	

}
