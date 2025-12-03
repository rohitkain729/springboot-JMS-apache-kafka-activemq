package com.app.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.app.store.MessageStore;

@Component
public class MessageProducer {

	@Value("${app.topic.name}")
	private String topic;

	@Autowired
	private MessageStore store;

	@Autowired
	private KafkaTemplate<String, String> template;

	public String sendMessage(String message) {

		template.send(topic, message);

//		store.addMessages(message);

		return "message sent";
	}

}
