package com.example.Memory_Service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.*;

import com.example.Memory_Service.dto.UserDto;
import com.example.Memory_Service.model.Memory;
import com.example.Memory_Service.service.MemoryJpaService;

@RestController

public class MemoryServiceController{
	
	@Autowired
	public MemoryJpaService memoryJpaService;
	@GetMapping("/memory")
	public ArrayList<Memory> getMemories(){
		return memoryJpaService.getMemories();
	}
	
	@GetMapping("/memory/user/{MemoryId}")
	public UserDto getUserByMemoryId(@PathVariable("MemoryId") Integer MemoryId) {
		return memoryJpaService.getUserByMemoryId(MemoryId);
	}
	
}