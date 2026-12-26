package project.nexux.DAO;

import project.nexux.entity.Users;

public interface UserDAO {

	public boolean isUserExists(String userName,String passWord);
	public void registerUser(Users user);

}

