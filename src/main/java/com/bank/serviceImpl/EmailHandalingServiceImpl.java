package com.bank.serviceImpl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Service;

import com.bank.service.EmailHandalingService;

@Service
public class EmailHandalingServiceImpl implements EmailHandalingService {
	
	final JavaMailSenderImpl mailSenderImpl;

	EmailHandalingServiceImpl(JavaMailSenderImpl mailSenderImpl) {
		this.mailSenderImpl = mailSenderImpl;
	}

	@Override
	public void welcomeEmailSendService(String to, String subject, String body) {
		
		
		SimpleMailMessage emailMessage = new SimpleMailMessage();
		
		emailMessage.setTo(to);
		emailMessage.setSubject(subject);
		emailMessage.setText(body);
		emailMessage.setFrom("suramwarakshay@gmail.com");
		
		mailSenderImpl.send(emailMessage);
		
	}

}
