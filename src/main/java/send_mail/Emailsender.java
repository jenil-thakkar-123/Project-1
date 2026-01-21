package send_mail;

import java.util.Properties; 
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Emailsender {
  public static void sendotp(String toemail,int otp)throws MessagingException {
	  
	  final String fromEmail = "sitaramjewellers5363@gmail.com"; // sender email
		final String password = "aocrahnoemawgglb"; // use app Password if 2FA enabled

		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587"); 
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");

		Session session = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(fromEmail, password);
			}
		});
		Message msg = new MimeMessage(session);
		msg.setFrom(new InternetAddress(fromEmail));
		msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toemail));
		msg.setSubject("Your OTP Code");
		msg.setText("Your OTP is: " + otp);
 
		Transport.send(msg);
	}
  public static void confirmAppByEvent(String toEmail, String status, String message) throws MessagingException {
	    final String fromEmail = "doctorfinder523@gmail.com";
	    final String password = "fanumvzyraszkgpd";

	    Properties props = new Properties();
	    props.put("mail.smtp.host", "smtp.gmail.com");
	    props.put("mail.smtp.port", "587");
	    props.put("mail.smtp.auth", "true");
	    props.put("mail.smtp.starttls.enable", "true");

	    Session session = Session.getInstance(props, new javax.mail.Authenticator() {
	        protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
	            return new javax.mail.PasswordAuthentication(fromEmail, password);
	        }
	    });

	    Message msg = new javax.mail.internet.MimeMessage(session);
	    msg.setFrom(new javax.mail.internet.InternetAddress(fromEmail));
	    msg.setRecipients(Message.RecipientType.TO, javax.mail.internet.InternetAddress.parse(toEmail));
	    msg.setSubject("Appointment " + status);
	    msg.setText(message);

	    javax.mail.Transport.send(msg);
	}
}
  
