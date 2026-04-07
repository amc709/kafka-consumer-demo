package com.amc.kafka_consumer_demo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EventService {

	@KafkaListener(topics = "test-topic", groupId = "user-group")
	public void eventProcess(String str) {
		System.out.println(str);
	}

}
