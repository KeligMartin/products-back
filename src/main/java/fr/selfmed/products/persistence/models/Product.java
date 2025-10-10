package fr.selfmed.products.persistence.models;

import fr.selfmed.products.consts.PRODUCT_STATUS;
import fr.selfmed.products.dto.product.ProductResource;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity(name = "products")
@Getter
public class Product
{
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(name = "name", length = 64)
	private String name;

	@Column(name = "reference", unique = false, length = 10)
	private String reference;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "price_ttc")
	private BigDecimal priceTtc;

	@Column(name = "price_htt")
	private BigDecimal priceHtt;

	@Column(name = "vat")
	private Float vat;

	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private PRODUCT_STATUS status;

	public ProductResource toResource() {
		return ProductResource
				.builder()
				.id(this.id)
				.name(this.name)
				.reference(this.reference)
				.createdAt(this.createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyy")))
				.priceTtc(this.priceTtc)
				.priceHtt(this.priceHtt)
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

	public void setPriceTtc(BigDecimal priceTtc) {
		this.priceTtc = priceTtc;
	}

	public void setPriceHtt(BigDecimal priceHtt) {
		this.priceHtt = priceHtt;
	}

	public void setVat(Float vat) {
		this.vat = vat;
	}

	public void setStatus(PRODUCT_STATUS status) {
		this.status = status;
	}
}
