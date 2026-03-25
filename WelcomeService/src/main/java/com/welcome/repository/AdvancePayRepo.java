package com.welcome.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.welcome.model.AdvanceHistory;

public interface AdvancePayRepo extends JpaRepository<AdvanceHistory, Long>{
	
	List<AdvanceHistory> findByUserId(Long userId);

}
