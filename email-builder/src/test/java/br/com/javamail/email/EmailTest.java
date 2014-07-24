package br.com.javamail.email;
import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;

import org.junit.Test;

import br.com.javamail.email.provider.SessionProvider;


public class EmailTest {

	@Test
	public void emailUnauthenticatedTest() {
		SessionProvider session = SessionProvider.unauthenticated("my.mail.host");

		EmailBody body = EmailBody.builder()
		        .replace("$name$", "jduv")
		        .delimiter('$')
		        .content("Hello $name$!")
		        .build();

		try {
			Email.session(session)
			        .from(new InternetAddress("from@myaddress.com"))
			        .to(new InternetAddress("target@theiraddress.com"))
			        .subject("Hello world")
			        .body(body)
			        .build()
			        .send();
		} catch (MessagingException e) {
			e.printStackTrace();
		}
	}

}
