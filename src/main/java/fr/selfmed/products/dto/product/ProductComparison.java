package fr.selfmed.products.dto.product;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductComparison {

	String ref;

	BigDecimal price;

	String currency;

	String producer;
}
