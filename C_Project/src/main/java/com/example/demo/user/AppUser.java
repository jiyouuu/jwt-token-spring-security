package com.example.demo.user;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Builder
@NoArgsConstructor
@Table(name = "users")
public class AppUser {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String username;
	
	@Column(nullable = false, unique= true)
	private String nickname;
	
	@Column(nullable = false)
	private String password;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserRole role;
	
	
	@Column(nullable = false)
	private boolean termsAgreed;   // (약관 동의) 
	
	@Column(nullable = false)
	private LocalDateTime createdAt = LocalDateTime.now();
	
	
	private LocalDateTime LastLoginAt = null;
	
	public void setLastLoginAt(LocalDateTime lastLoginAt) {
		LastLoginAt = lastLoginAt;
	}

    @Builder
    public AppUser(String username,
                   String nickname,
                   String password,
                   UserRole role,
                   boolean termsAgreed,
                   String socialProvider,
                   String socialId,
                   String profileImageUrl) {
        this.username = username;
        this.nickname = nickname;
        this.password = password;
        this.role = role;
        this.termsAgreed = termsAgreed;
        this.socialProvider = socialProvider;
        this.socialId = socialId;
        this.profileImageUrl = profileImageUrl;
    }
	
	// ----- 소셜 로그인 정보 ------ 
	@Column(length=50)
	private String socialProvider;  // ex) "google", "kakao" 소셜 제공자 
	
	@Column(unique = true)
	private String socialId;  // socialProvider가 제공하는 고유 id
	
	@Column
	private String profileImageUrl;  // 프로필 이미지 url
	
	
	
    // 소셜 로그인 시 기존 회원 정보 업데이트
    // 구글쪽 이미지랑 연관시키고 싶으면 필요한 업데이트 메소드 
    public void updateSocialInfo(String nickname, String profileImageUrl) {
        this.nickname = nickname;
        this.profileImageUrl = profileImageUrl;
    }
}
