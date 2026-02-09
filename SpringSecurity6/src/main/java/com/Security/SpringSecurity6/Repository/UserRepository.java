package com.Security.SpringSecurity6.Repository;

import com.Security.SpringSecurity6.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User , Long> {
    User findByUsername(String username);
}