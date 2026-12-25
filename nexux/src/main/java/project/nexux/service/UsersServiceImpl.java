package project.nexux.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import project.nexux.DAO.UserDAO;
import project.nexux.DTO.UsersDTO;
import project.nexux.entity.Users;

@Service
public class UsersServiceImpl implements UsersService{
	
	@Autowired
	UserDAO usersDao;
	
	@Override
	public boolean isUserExists(String userName, String passWord) {
		return usersDao.isUserExists(userName, passWord);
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
