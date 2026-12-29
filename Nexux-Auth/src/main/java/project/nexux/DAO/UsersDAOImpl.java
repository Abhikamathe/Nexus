package project.nexux.DAO;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import project.nexux.entity.Users;
import project.nexux.repository.UserRepository;

@Component
public class UsersDAOImpl implements UserDAO{
	
	@Autowired
	UserRepository userRepository;
	
	@Override
	public boolean isUserExists(String userName, String passWord) {
		return userRepository.existsById(userName);
	}

	@Override
	public void registerUser(Users users) {
		userRepository.save(users);
	}

	@Override
	public Iterator<Users> getListOfUsers() {
		return userRepository.findAll().iterator();
	}

}
