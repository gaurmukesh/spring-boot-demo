package com.mg.springboot.demo.spring_boot_demo.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {
	// inject properties for : coachName and teamName
	@Value("${coach.name}")
	private String coachName;
	@Value("${team.name}")
	private String teamName;

	@GetMapping("/hello")
	public String sayHello() {
		return "Hello AI Worlds";
	}

	@GetMapping("teamInfo")
	public String getCoachInfo() {
		return "coach:  " + coachName + "  ,Team " + teamName;
	}
}
