package project.nexux.service;

import java.util.Iterator;

import project.nexux.DTO.UsersDTO;

public interface UsersService {
	
	public boolean forgotPassword(String userName,String newPassword ,String OTP);
	public void registerUser(UsersDTO userDTO);
	public Iterator<UsersDTO> getListOfUsers();
	
}
