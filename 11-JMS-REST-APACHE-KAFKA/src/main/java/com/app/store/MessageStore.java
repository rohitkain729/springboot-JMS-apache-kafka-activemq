package com.app.store;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class MessageStore {

//	@Autowired
//	private KafkaTemplate<String, String> template;

	private List<String> messagesList = new ArrayList<>();

	public void addMessages(String messages) {

		messagesList.add(messages);
	}

	public List<String> showAllMessages() {

		return messagesList;
	}

}
