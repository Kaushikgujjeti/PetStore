package com.example.PetStore.service;

import com.example.PetStore.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private JavaMailSender mailSender;

    private Map<String, String> otpStorage = new HashMap<>();

    public String sendOtp(String email){

        String otp = generateOtp();
        otpStorage.put(email, otp);

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setFrom("kaushikgujjeti6@gmail.com");
            message.setSubject("Your OTP Code");
            message.setText("Hello,\n\nYour OTP is: " + otp + "\n\nDo not share it.");

            mailSender.send(message);

            System.out.println("EMAIL SENT SUCCESSFULLY TO: " + email);
            return "OTP sent to email";

        } catch (Exception e) {
            System.out.println("EMAIL FAILED");
            e.printStackTrace();
            return "Failed to send OTP";
        }
    }

    private String generateOtp() {
        int otp = 1000 + (int)(Math.random() * 9000);
        return String.valueOf(otp);
    }

	public boolean verifyOtp(String email, String userOtp){
	    String storedOtp = otpStorage.get(email);

	    if(storedOtp != null && storedOtp.equals(userOtp)){
	        otpStorage.remove(email);
	        return true;
	    }
	    return false;
	}
};