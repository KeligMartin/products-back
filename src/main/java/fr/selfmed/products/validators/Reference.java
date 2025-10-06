package fr.selfmed.products.validators;

import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Reference {
	String message() default "Format de reference invalide";
	Class<?>[] groups() default {};
	Class<? extends Payload>[] payload() default {};
}
