package com.welcome.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

@Component
public class Util {

	//(09:26:03 PM)
	public static String getFormattedDate(LocalDateTime localDateTime) {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy hh:mm:ss a");
	    return localDateTime.format(formatter); 
	}
}
