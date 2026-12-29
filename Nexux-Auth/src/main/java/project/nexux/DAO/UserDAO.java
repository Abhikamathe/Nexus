package project.nexux.DAO;

import java.util.Iterator;

import project.nexux.DTO.UsersDTO;
import project.nexux.entity.Users;

public interface UserDAO {

	public boolean isUserExists(String userName,String passWord);
	public void registerUser(Users user);
	public Iterator<Users> getListOfUsers();


}

