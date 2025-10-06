package fr.selfmed.products.dto.product;

import fr.selfmed.products.consts.PRODUCT_STATUS;
import fr.selfmed.products.validators.Reference;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductRequest {

	@Size(max = 10)
	private String name;

	@Size(max = 10)
	@Reference()
	private String reference;

	@PositiveOrZero
	private BigDecimal priceHtt;

	@PositiveOrZero
	private BigDecimal price;

	@PositiveOrZero
	private Float vat;

	private PRODUCT_STATUS status;
}
