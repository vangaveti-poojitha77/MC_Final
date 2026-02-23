package com.example.Memory_Service.repository;


import java.util.*;

import com.example.Memory_Service.dto.UserDto;
import com.example.Memory_Service.model.Memory;
import com.example.Memory_Service.dto.UserDto;


public interface MemoryServiceRepository {
	ArrayList<Memory> getMemories();
	UserDto getUserByMemoryId(Integer MemoryId);
//	ArrayList<Memory> getMemoriesByCountry(String country);
//	ArrayList<Memory> getMemoriesByUserId(int userId);
//	ArrayList<Memory> getMemoriesByState(String state);
//	List<String> getStatesByUser(int userId);
//	List<Map<String,Object>> getUserSummary(int userId);
//	 Memory getMemoryById(int memoryId);
//	 ArrayList<Memory> getMemoryByBudget(int budget);
}