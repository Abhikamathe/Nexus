package project.nexux.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import project.nexux.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, String> {

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value = "UPDATE users SET password = :password WHERE username = :username")
    int updatePassword(@Param("username") String username, @Param("password") String password);
}
