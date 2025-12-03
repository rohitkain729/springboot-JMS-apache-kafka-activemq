package com.app.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.app.store.MessageStore;

@Component
public class MessageConsumer {

	@Autowired
	private MessageStore store;

	@Value("${app.topic.name}")
	private String topic;

//	@KafkaListener(topics = "topic", groupId = "grp1")
	@KafkaListener(topics = "${app.topic.name}", groupId = "grp2")
	public void readMessage(String message) {

		// add the receive message to MessageStore
		store.addMessages(message);
	}
}
