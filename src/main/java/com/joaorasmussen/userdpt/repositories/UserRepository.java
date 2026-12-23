package com.joaorasmussen.userdpt.repositories;

import com.joaorasmussen.userdpt.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
