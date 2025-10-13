package com.example.demo.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface AppUserRepository extends JpaRepository<AppUser, Long>{

	Optional<AppUser> findByUsername(String username);

	// 소셜아이디를 기준으로 찾기
	Optional<AppUser> findBySocialId(String socialId);
	
	
	boolean existsByUsername(String username);
	boolean existsByNickname(String nickname);

}
