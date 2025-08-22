package com.nazir.enotes.service;

import com.nazir.enotes.dto.LoginRequest;
import com.nazir.enotes.dto.LoginResponse;
import com.nazir.enotes.dto.UserRequest;

public interface AuthService {

	public Boolean register(UserRequest userDto, String url) throws Exception;

	public LoginResponse login(LoginRequest loginRequest);
	
}
