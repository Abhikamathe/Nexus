package project.nexux.service;

import java.util.Iterator;

import project.nexux.DTO.UsersDTO;

public interface UsersService {
	
	public boolean isUserExists(String userName,String passWord);
	public void registerUser(UsersDTO userDTO);
	public Iterator<UsersDTO> getListOfUsers();
	
}
