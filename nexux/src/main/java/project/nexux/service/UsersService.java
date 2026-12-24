package project.nexux.service;

import project.nexux.DTO.UsersDTO;

public interface UsersService {
	
	public boolean isUserExists(String userName,String passWord);
	public void registerUser(UsersDTO userDTO);
	
}
