package com.leap.taskmanagement.repository;

import com.leap.taskmanagement.entity.User;   // ← make sure this import is correct
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}