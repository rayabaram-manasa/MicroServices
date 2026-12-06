package com.manasa.client;

import org.springframework.web.client.RestClient;

public class CourseClient {

private final RestClient restClient;
	
	public CourseClient(RestClient.Builder builder) {
		this.restClient = builder.baseUrl("http://localhost:8082").build();
	}
}


