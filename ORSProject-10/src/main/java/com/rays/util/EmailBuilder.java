
package com.rays.util;

import java.util.HashMap;

public class EmailBuilder {

	public static String getUserRegistrationMessage(HashMap<String, String> map) {

		StringBuilder msg = new StringBuilder();

		msg.append("<html><body>");

		msg.append("<h2>Registration Successful!</h2>");

		msg.append("<h1>Hi " + map.get("firstName") + " " + map.get("lastName") + "!</h1>");

		msg.append("<p>Greetings from Rays Technologies!</p>");

		msg.append("<p>Congratulations! Your registration for "
				+ "<b>ORS Project 10</b> has been completed successfully.</p>");

		msg.append("<p>You can now access your ORS account and use "
				+ "the available services through our online application.</p>");

		msg.append("<p>Click the link below to log in to your account:</p>");

		msg.append("<p><a href='http://localhost:4200/login'>" + "Login to ORS Project 10</a></p>");

		msg.append("<p><b>Login ID:</b> " + map.get("loginId") + "</p>");
		
		msg.append("<p><b>Password:</b> " + map.get("password") + "</p>");

		msg.append("<p>For security reasons, please do not share your " + "login credentials with anyone.</p>");

		msg.append("<p>We look forward to providing you with a great experience.</p>");

		msg.append("<p>Best Regards,<br>" + "<b>Rays Technologies</b><br>" + "ORS Project 10 Team</p>");

		msg.append("</body></html>");

		return msg.toString();
	}

	public static String getForgetPasswordMessage(HashMap<String, String> map) {

		StringBuilder msg = new StringBuilder();

		msg.append("<HTML><BODY>");
		msg.append("<H1>Your password is reccovered !! " + map.get("firstName") + " " + map.get("lastName") + "</H1>");
		msg.append("<P><B>To access account user Login Id : " + map.get("loginId") + "<BR>" + " Password : "
				+ map.get("password") + "</B></p>");
		msg.append("</BODY></HTML>");

		return msg.toString();

	}

	public static String getChangePasswordMessage(HashMap<String, String> map) {

		StringBuilder msg = new StringBuilder();

		msg.append("<HTML><BODY>");
		msg.append("<H1>Your Password has been changed Successfully !! " + map.get("firstName") + " "
				+ map.get("lastName") + "</H1>");
		msg.append("<P><B>To access account user Login Id : " + map.get("loginId") + "<BR>" + " Password : "
				+ map.get("password") + "</B></p>");
		msg.append("</BODY></HTML>");

		return msg.toString();
	}
}
