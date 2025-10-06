package fr.selfmed.products.persistence.models;

import fr.selfmed.products.consts.PRODUCT_STATUS;
import fr.selfmed.products.dto.product.ProductResource;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity(name = "products")
@Getter
public class Product
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(name = "name", length = 64)
	private String name;

	@Column(name = "reference", unique = true, length = 10)
	private String reference;

	private LocalDateTime createdAt;

	private BigDecimal priceTTC;

	private BigDecimal price;

	private Float vat;

	@Enumerated(EnumType.STRING)
	private PRODUCT_STATUS status;

	public ProductResource toResource() {
		return ProductResource
				.builder()
				.id(this.id)
				.name(this.name)
				.reference(this.reference)
				.createdAt(this.createdAt)
				.price(this.priceTTC)
				.vat(this.vat)
				.status(this.status)
				.build();
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setPriceTTC(BigDecimal priceTTC) {
		this.priceTTC = priceTTC;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public void setVat(Float vat) {
		this.vat = vat;
	}

	public void setStatus(PRODUCT_STATUS status) {
		this.status = status;
	}
}
