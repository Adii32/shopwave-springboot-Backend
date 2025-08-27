package com.shopwave.Repostitory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopwave.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
	public User findByName(String username);

}
