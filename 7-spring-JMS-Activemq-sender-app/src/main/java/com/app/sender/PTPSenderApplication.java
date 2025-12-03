package com.app.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class PTPSenderApplication implements CommandLineRunner {

	@Autowired
	private JmsTemplate template;

	@Override
	public void run(String... args) throws Exception {

		template.send("testmq1", ses -> ses.createTextMessage("from the sender::" + new Date()));
		System.out.println("Sender has sent the message");

	}

}
