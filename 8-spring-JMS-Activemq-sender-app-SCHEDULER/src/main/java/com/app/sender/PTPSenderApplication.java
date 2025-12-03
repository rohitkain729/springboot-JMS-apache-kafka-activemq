package com.app.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PTPSenderApplication {

	@Autowired
	private JmsTemplate template;

	@Scheduled(cron = "*/10 * * * * *") // every 10 sec
	public void sendMessage() throws Exception {

		template.send("testmq5", ses -> ses.createTextMessage("from the sender::" +"hi i love you rohit::"+ new Date()));
		System.out.println("Sender has sent the message");

	}

}
