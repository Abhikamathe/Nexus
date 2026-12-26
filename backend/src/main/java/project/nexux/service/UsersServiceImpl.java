
package project.nexux.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import project.nexux.DAO.UserDAO;
import project.nexux.DTO.UsersDTO;
import project.nexux.entity.Users;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UserDAO usersDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public boolean isUserExists(String userName, String passWord) {
        return usersDao.isUserExists(userName, passWord);
    }

    @Override
    public void registerUser(UsersDTO userDTO) {

        Users users = new Users();

        BeanUtils.copyProperties(userDTO, users);

      
        users.setPassword(
            passwordEncoder.encode(userDTO.getPassword())
        );

        usersDao.registerUser(users);
    }
}
