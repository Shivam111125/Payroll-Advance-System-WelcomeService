package com.welcome.user.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.welcome.model.AdvanceHistory;
import com.welcome.model.User;
import com.welcome.repository.AdvancePayRepo;
import com.welcome.repository.UserRepository;
import com.welcome.utility.Util;

@Service
public class UserService {
	private String fromMail = "shivamkushwaha12333@gmail.com";
	 
	public UserService(){
		
	}
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	AdvancePayRepo advHistory;
	
	@Autowired
	RestTemplate restTemplate;
	
	public String signup(User user) {
	    if(userRepo.findByEmail(user.getEmail()).isPresent()) {
	        return "Email already present";
	    }

	    try {
	        String url = "http://localhost:8083/mail/sendMail";

	        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
	        body.add("toMail", user.getEmail());
	        body.add("fromMail", fromMail);
	        body.add("subject", "Welcome");
	        body.add("text", "Signup successful");

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

	        HttpEntity<MultiValueMap<String, Object>> request =
	                new HttpEntity<>(body, headers);

	        restTemplate.postForEntity(url, request, String.class);

	    } catch (Exception e) {
	        System.out.println("Mail failed but signup continue ✅");
	    }

	    userRepo.save(user);
	    return "User signup successfully";
	}
	
	public String login(String email, String password) {

	    User user = userRepo.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    if (!user.getPassword().equals(password)) {
	        return "Invalid credentials";
	    }

	    return "Login successful";
		/* return jwtUtil.generateToken(user.getEmail(), user.getRole()); */
	}

	public List<User> getAlluser() {
		return userRepo.findAll();
	}

	public void deleteUser(Long id) {
		userRepo.deleteById(id);
		
	}

	public void updateUser(long id, User usr) {
		  User existingUser = userRepo.findById(id)
		            .orElseThrow(() -> new RuntimeException("User not found"));

		    existingUser.setEmail(usr.getEmail());
		    existingUser.setName(usr.getName());
		    existingUser.setPassword(usr.getPassword());
		    addAdvance(id, usr);

		    userRepo.save(existingUser);
	}
	public void addAdvance(Long userId, User usr) {
	    User user = userRepo.findById(userId).get();

	    AdvanceHistory history = new AdvanceHistory();
	    history.setAmount(usr.getAdvanceAmount());
	    history.setDate(Util.getFormattedDate(LocalDateTime.now()));
	    history.setUser(user);
	    history.setPaymentMode(usr.getPaymentMode());
	    advHistory.save(history);
	    user.setAdvanceAmount(user.getAdvanceAmount()==null ? 0 + usr.getAdvanceAmount() : usr.getAdvanceAmount());
	    userRepo.save(user);
	}

	public List<AdvanceHistory> findByUserId(Long id) {
	    return advHistory.findByUserId(id);
	}
}
