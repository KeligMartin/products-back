package fr.selfmed.products.controllers.auth;

import fr.selfmed.products.dto.auth.LoginDto;
import fr.selfmed.products.dto.auth.LoginResponse;
import fr.selfmed.products.dto.auth.RegisterDto;
import fr.selfmed.products.persistence.models.User;
import fr.selfmed.products.services.auth.AuthService;
import fr.selfmed.products.services.auth.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
public class AuthController {
	private final JwtService jwtService;

	private final AuthService authenticationService;

	public AuthController(JwtService jwtService, AuthService authenticationService) {
		this.jwtService = jwtService;
		this.authenticationService = authenticationService;
	}

	@PostMapping("/signup")
	public ResponseEntity<User> register(@RequestBody RegisterDto registerUserDto) {
		User registeredUser = authenticationService.signup(registerUserDto);

		return ResponseEntity.ok(registeredUser);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginDto loginUserDto) {
		User authenticatedUser = authenticationService.authenticate(loginUserDto);

		String jwtToken = jwtService.generateToken(authenticatedUser);

		LoginResponse loginResponse = LoginResponse.builder().token(jwtToken)
				.expiresIn(jwtService.getExpirationTime()).build();

		return ResponseEntity.ok(loginResponse);
	}
}
