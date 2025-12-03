package com.app.receiver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class PTPReceiverApplication {

	@Autowired
	private JmsTemplate template;

	@JmsListener(destination = "testmq1")
	public void readMessage(String message) {
		System.out.println("Receiver Message ::" + message);

		
		
	}

}
