package project.nexux.DAO;

import java.util.Iterator;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import project.nexux.entity.Users;
import project.nexux.repository.UserRepository;

@Component
public class UsersDAOImpl implements UserDAO{
	
	@Autowired
	UserRepository userRepository;
	
	@Override
	public boolean forgotPassword(String username,String newPassword) {
		 if(userRepository.updatePassword(username, newPassword)==1) {
			 return true;
		 }else {
			 return false;
		 }
	}

	@Override
	public void registerUser(Users users) {
		userRepository.save(users);
	}

	@Override
	public Iterator<Users> getListOfUsers() {
		return userRepository.findAll().iterator();
	}

	@Override
	public boolean isUserExists(String UserName) {
		return userRepository.existsById(UserName);
	}

}
