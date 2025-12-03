package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.producer.MessageProducer;
import com.app.store.MessageStore;

@RestController
@RequestMapping("/kafka/test")
public class KafkaMessageOperationController {

	@Autowired
	private MessageProducer prod;

	@Autowired
	private MessageStore store;

	@PostMapping("/sent")
	public ResponseEntity<String> SendMessage(@RequestParam("message") String message) {

		// send the message through producer
		String message1 = prod.sendMessage(message);

		return new ResponseEntity<String>(message1, HttpStatus.OK);
	}

	@GetMapping("/readAll")
	public ResponseEntity<List<String>> showAllMessages() {
//		     read all the messages from the messages store
		return new ResponseEntity<List<String>>(store.showAllMessages(), HttpStatus.OK);
	}

}