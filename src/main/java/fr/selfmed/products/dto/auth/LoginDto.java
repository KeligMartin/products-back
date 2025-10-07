package fr.selfmed.products.dto.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDto {
	private String email;

	private String password;
}