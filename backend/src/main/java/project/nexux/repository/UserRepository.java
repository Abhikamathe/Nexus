package project.nexux.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import project.nexux.entity.Users;

public interface UserRepository extends JpaRepository<Users, String>
{

}
