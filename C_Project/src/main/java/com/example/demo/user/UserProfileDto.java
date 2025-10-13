package com.example.demo.user;

import lombok.Getter;

@Getter
public class UserProfileDto {
	  private final String nickname;
	    // private final String email;
	    private final String profileImage;
	    private final String kakaoId; 

	    // 엔티티를 받아서 DTO를 생성하는 생성자
	    public UserProfileDto(AppUser user) {
	        this.nickname = user.getNickname();
	       // this.email = user.getEmail();
	        this.profileImage = user.getProfileImageUrl();
	       this.kakaoId = user.getSocialId(); // AppUser에 소셜 ID 필드가 있다고 가정
	    }

}
