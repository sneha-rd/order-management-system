package com.completeguide.inventory_service.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
	
	@GetMapping("/hello")
	public String getUsers() {
		return "Hello from Inventory controller";
	}

}
