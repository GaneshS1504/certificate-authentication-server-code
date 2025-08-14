package com.ssl.server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/server")
@RestController
public class ServerController {
	
	@GetMapping
	public String getResourseFromSerevr() {
		return "shared resource";
	}
}
