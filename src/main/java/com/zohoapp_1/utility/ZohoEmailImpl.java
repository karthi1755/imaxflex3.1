package com.zohoapp_1.utility;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Component
public class ZohoEmailImpl implements ZohoEmail{
	@Autowired

	private JavaMailSender sender;
	@Override
	
	public void sendEmail(String to, String sub, String text) {
		
		SimpleMailMessage s=new SimpleMailMessage();
		
		s.setTo(to);
		s.setSubject(sub);
		s.setText(text);
		
		sender.send(s);
		
		
	}

}
