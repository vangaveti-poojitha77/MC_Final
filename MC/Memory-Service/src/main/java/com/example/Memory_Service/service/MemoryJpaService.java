package com.example.Memory_Service.service;
import java.util.ArrayList;
import java.util.List;

import com.example.Memory_Service.model.Memory;
import com.example.Memory_Service.repository.*;


import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.Memory_Service.dto.UserDto;
@Service
public class MemoryJpaService implements MemoryServiceRepository{
	@Autowired
	public MemoryServiceJpaRepository memoryServiceJpaRepository;
	 @Autowired
	 private WebClient webClient;

	public ArrayList<Memory> getMemories(){
		List<Memory> mems=memoryServiceJpaRepository.findAll();
		ArrayList<Memory> memlist=new ArrayList<>(mems);
		return memlist;
		
	}
	
	public UserDto getUserByMemoryId(Integer MemoryId) {
	    try {
	        Memory mem = memoryServiceJpaRepository.findById(MemoryId).get();
	        int UserId = mem.getUser_id();
	        System.out.println(UserId);
	        // Make HTTP request to get product details
	        UserDto UserDetails = webClient.get().uri("http://users-service:5001/user/" + UserId)
	                    .retrieve().bodyToMono(UserDto.class).block();
	        return UserDetails;
	    } catch (Exception e) {
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
	    }
	}
}