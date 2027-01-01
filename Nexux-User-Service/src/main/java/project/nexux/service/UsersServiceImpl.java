package project.nexux.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import project.nexux.DAO.UserDAO;
import project.nexux.DTO.UsersDTO;
import project.nexux.entity.Users;

@Service
public class UsersServiceImpl implements UsersService{
	
	@Autowired
	UserDAO usersDao;
	@Autowired
	StringRedisTemplate redisTemplate;
	
	
	@Override
	public boolean forgotPassword(String userName,String newPassword ,String OTP) {
		String key = "user:"+userName;
		String value = redisTemplate.opsForValue().get(key);
		System.out.println(value);
		System.out.println("forgot fired");
		if(OTP.equals(value)) {
			System.out.println("key deleted");
			redisTemplate.delete(key);
			return usersDao.forgotPassword(userName,newPassword);
		}
		return false;
	}

	@Override
	public void registerUser(UsersDTO userDTO) {
	
		Users users = new Users();	
		BeanUtils.copyProperties(userDTO, users);
		usersDao.registerUser(users);
	}

	@Override
	public Iterator<UsersDTO> getListOfUsers() {
		List<UsersDTO> dtoList = new ArrayList<>();
		Iterator<Users> iter = usersDao.getListOfUsers();
		while(iter.hasNext()) {
			UsersDTO dto = new UsersDTO();
			BeanUtils.copyProperties(iter.next(), dto);
			dtoList.add(dto);
		}
		
		return dtoList.iterator();
	}

}
