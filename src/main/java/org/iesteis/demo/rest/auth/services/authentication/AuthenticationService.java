package org.iesteis.demo.rest.auth.services.authentication;

import org.iesteis.demo.rest.auth.dto.JwtAuthResponse;
import org.iesteis.demo.rest.auth.dto.UserSignInRequest;
import org.iesteis.demo.rest.auth.dto.UserSignUpRequest;

public interface AuthenticationService {
    JwtAuthResponse signUp(UserSignUpRequest request);

    JwtAuthResponse signIn(UserSignInRequest request);
}