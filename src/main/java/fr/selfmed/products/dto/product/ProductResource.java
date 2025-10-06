package fr.selfmed.products.dto.product;

import fr.selfmed.products.consts.PRODUCT_STATUS;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ProductResource {

	private String id;

	private String name;

	private String reference;

	private LocalDateTime createdAt;

	private BigDecimal priceHtt;

	private BigDecimal price;

	private Float vat;

	private PRODUCT_STATUS status;
}
