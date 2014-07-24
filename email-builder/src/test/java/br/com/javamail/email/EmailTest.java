package br.com.javamail.email;
import javax.mail.MessagingException;
import javax.mail.internet.InternetAddress;

import org.junit.Test;

import br.com.javamail.email.provider.AuthenticatedSessionProvider;
import br.com.javamail.email.provider.SessionProvider;


public class EmailTest {

	@Test
	public void emailAuthenticatedTest() {
		SessionProvider session = AuthenticatedSessionProvider.host("smtp.gmail.com",465).tlsAuth("vieiraviudes@gmail.com", "");
		EmailBody body = EmailBody.builder()
		        .content("Hello Andersonviudes!")
		        .build();

		try {
			Email.session(session)
			        .from(new InternetAddress("andersonvieiraviudes@gmail.com"))
			        .to(new InternetAddress("andersonvieiraviudes@gmail.com"))
			        .subject("TEstes de Email")
			        .body(body)
			        .build()
			        .send();
		} catch (MessagingException e) {
			e.printStackTrace();
		}
	}

}
