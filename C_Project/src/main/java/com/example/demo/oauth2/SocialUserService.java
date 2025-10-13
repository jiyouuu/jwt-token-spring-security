package com.example.demo.oauth2;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.user.AppUser;
import com.example.demo.user.AppUserRepository;
import com.example.demo.user.UserRole;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SocialUserService {

	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;
	
	// REQUIRES_NEW를 대체
	// 1. REQUIRD : 기존 트랜잭션 재사용
	// 2. SUPPORTS : 트랜잭션이 있으면 사용, 없으면 없이 실행
	// 3. MANDATORY : 기존 트랜잭션 필수
	// 4. NOT_SUPPORTED : 트랜잭션 없이 실행.
	
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public AppUser saveOrUpdateSocialMember(SocialUserInfo socialUserInfo, String provider) {
		String socialId = provider + "_" + socialUserInfo.getId(); //  소셜제공자 + 사용자 id 조합으로 새로운 아이디 생성
		
		Optional<AppUser> existingUserOpt = this.appUserRepository.findBySocialId(socialId);
		
		if(existingUserOpt.isPresent()) {
			AppUser existingUser = existingUserOpt.get();
			existingUser.setLastLoginAt(LocalDateTime.now());
			return this.appUserRepository.save(existingUser);
		} else {
			  AppUser newUser = AppUser.builder()
                .username(generateUniqueUsername(socialUserInfo.getEmail()))
                // 실제로 후에 , 이메일을 받게된다면 
                // email(socialUserInfo.getEmail() != null ? socialUserInfo.getEmail() : generateTempEmail(socialUserInfo.getName()));
                .nickname(socialUserInfo.getName())
                .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                .role(UserRole.USER)
                .termsAgreed(true)
                .socialProvider(provider)
                .socialId(socialId)
                .profileImageUrl(socialUserInfo.getProfileImageUrl())
                .build();
			  newUser.setLastLoginAt(LocalDateTime.now());
			  return this.appUserRepository.save(newUser);
		}

	}
	
	
//	private String generateTempEmail(String name) {
//        return name.replaceAll("\\s+", "") + "_" + UUID.randomUUID().toString().substring(0, 8) + "@social.user.temp";
//	}

	
	

	private String generateUniqueUsername(String email) {
		if(email == null) {
			return "social_user" + UUID.randomUUID().toString().substring(0,8);
		}
		String baseUsername = email.split("@")[0];
		String username = baseUsername;
		
		// DB에서 사용자명 중복 확인 => 중복 발생 시 
		if(!isValidUsername(username)) {  // 여기서 예외를 던저도 되고, 기본값으로 줘도 됨
			username = "기본 사용자";
		}
		
		int cnt  = 1;
		while(this.appUserRepository.existsByUsername(username) || !isValidUsername(username)) {
			username = baseUsername + "_" + cnt++;
			if(!isValidUsername(username)) {
				username = username.substring(0, Math.min(username.length(), 15));
			}
		}
		return username;
	}
	
	
	public boolean isValidUsername(String username) {
		// 허용 문자 (영문, 숫자, _)
		if(!username.matches("^[a-zA-Z0-9_]+$")) {
			return false;
		}
		// 길이 제한
		if(username.length()< 3 || username.length() >15) {
			return false;
		}
		return true;
	}
	
}















