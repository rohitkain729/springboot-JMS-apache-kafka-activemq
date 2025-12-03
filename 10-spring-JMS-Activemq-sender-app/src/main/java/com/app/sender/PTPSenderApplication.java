package com.app.sender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import com.app.model.Product;

@Component
public class PTPSenderApplication implements CommandLineRunner {

	@Autowired
	private JmsTemplate template;

	@Override
	public void run(String... args) throws Exception {
		Product p = new Product(101, "rohit", "40Cr", 72.5f);
		template.convertAndSend("testmq3", p);
		System.out.println("Sender has sent Object message");
	}
}
