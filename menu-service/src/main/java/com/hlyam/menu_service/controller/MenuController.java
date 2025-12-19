package com.hlyam.menu_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu")
public class MenuController {
	private final List<String> menu = List.of("pizza","burger","pasta");
	@GetMapping("/check")
	public boolean checkItems(@RequestParam String name) {
		return menu.contains(name.toLowerCase());
	}
}
