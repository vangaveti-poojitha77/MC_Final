package com.example.Users_Service.repository;
import com.example.Users_Service.model.User;
import java.util.*;


//this is neww
 public interface UserServiceRepository{
	 ArrayList<User>getUsers();
	 User getUserById(int UserId);
//	 User getUserById(int userId);
//	 User updateUser(User user,int userId);
//	 User addUser(User user);
//	 void deleteUser(int userId);
 }
