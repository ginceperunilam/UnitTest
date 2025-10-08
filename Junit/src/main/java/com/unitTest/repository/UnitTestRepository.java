package com.unitTest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.unitTest.model.User;

@Repository
public interface UnitTestRepository extends JpaRepository<User, Long>
{
	@Query("SELECT u.firstName FROM User u")
    List<String> findUserNames();
}
