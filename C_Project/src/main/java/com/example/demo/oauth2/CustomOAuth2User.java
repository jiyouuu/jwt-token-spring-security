package com.example.demo.oauth2;

import java.util.Collection;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.example.demo.user.AppUser;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CustomOAuth2User implements OAuth2User {

	private final AppUser appUser;
	private final Map<String, Object> attributes;
	private final String nameAttributeKey;
	private final Collection<? extends GrantedAuthority> authorities;
	
	@Override
	public Map<String, Object> getAttributes() {
		return attributes;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getName() {
		 return String.valueOf(attributes.get(nameAttributeKey));
	}
	
	public AppUser getAppUser() {
		return appUser;
	}
	
	public String getNickname() {
		return appUser.getNickname();
	}
	
	public String getProfileImageUrl() {
		return appUser.getProfileImageUrl();
	}

}
