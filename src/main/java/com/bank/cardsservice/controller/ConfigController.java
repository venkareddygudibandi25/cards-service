package com.bank.cardsservice.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RefreshScope
public class ConfigController {

	@Value("${app.service-name}")
	private String serviceName;

	@Value("${app.environment}")
	private String environment;

	@Value("${message.text}")
	private String message;

	@GetMapping("/config")
	public Map<String, String> config() {

		Map<String, String> response = new HashMap<>();

		response.put("serviceName", serviceName);
		response.put("environment", environment);
		response.put("message", message);

		return response;
	}
}
