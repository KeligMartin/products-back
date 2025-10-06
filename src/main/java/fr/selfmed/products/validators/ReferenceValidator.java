package fr.selfmed.products.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ReferenceValidator implements ConstraintValidator<Reference, String> {

	@Override
	public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
		return s.matches("^[A-Za-z]{2}-\\d{4}-[A-Za-z]{2}$");
	}
}
