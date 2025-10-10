package fr.selfmed.products.services.mysql;

import fr.selfmed.products.dto.product.ProductComparison;
import fr.selfmed.products.dto.product.ProductRequest;
import fr.selfmed.products.dto.product.ProductResource;
import fr.selfmed.products.dto.product.ProductStatusRequest;
import fr.selfmed.products.exceptions.CommonNotFoundException;
import fr.selfmed.products.persistence.models.Product;
import fr.selfmed.products.persistence.repositories.ProductRepository;
import fr.selfmed.products.services.ProductService;
import fr.selfmed.products.services.external.ProductServiceExternal;
import org.apache.commons.lang3.ObjectUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class ProductServiceMySQL implements ProductService {

	private final ProductRepository productRepository;
	private final ProductServiceExternal productServiceExternal;

	public ProductServiceMySQL(ProductRepository productRepository, ProductServiceExternal productServiceExternal) {
		this.productRepository = productRepository;
		this.productServiceExternal = productServiceExternal;
	}

	@Override
	public List<ProductResource> findAll() {
		return this.productRepository.findAll().stream().map(Product::toResource).toList();
	}

	@Override
	public Product findById(String id) {
		return this.productRepository.findById(id).orElseThrow(() -> new CommonNotFoundException("Produit introuvable"));
	}

	@Override
	public void updateStatus(String productId, ProductStatusRequest status) {
		Product product = this.findById(productId);
		product.setStatus(status.getStatus());
		this.productRepository.save(product);
	}

	@Override
	public void update(String productId, ProductRequest productRequest) {
		Product product = this.findById(productId);
		var priceHtt = ObjectUtils.firstNonNull(productRequest.getPriceHtt(), product.getPriceHtt());
		var vat = ObjectUtils.firstNonNull(productRequest.getVat(), product.getVat());
		product.setName(ObjectUtils.firstNonNull(productRequest.getName(), productRequest.getName()));
		product.setPriceHtt(priceHtt);
		product.setVat(vat);
		product.setReference(ObjectUtils.firstNonNull(productRequest.getReference(), product.getReference()));
		product.setStatus(ObjectUtils.firstNonNull(productRequest.getStatus(), product.getStatus()));
		product.setPriceTtc(priceHtt.add(priceHtt.multiply(BigDecimal.valueOf(vat / 100))));
		this.productRepository.save(product);
	}

	@Override
	public void delete(String productId) {
		Product product = this.findById(productId);
		this.productRepository.deleteById(product.getId());
	}

	@Override
	public void create(ProductRequest productRequest) {
		var priceHtt = productRequest.getPriceHtt();
		var vat = productRequest.getVat();
		Product product = new Product();
		product.setName(productRequest.getName());
		product.setVat(productRequest.getVat());
		product.setPriceHtt(productRequest.getPriceHtt());
		product.setPriceTtc(priceHtt.add(priceHtt.multiply(BigDecimal.valueOf(vat / 100))));
		product.setStatus(productRequest.getStatus());
		product.setReference(productRequest.getReference());
		product.setCreatedAt(LocalDateTime.now());
		this.productRepository.save(product);
	}

	@Override
	public List<ProductComparison> compare(String ref) {
		return this.productServiceExternal.getByRef(ref);
	}
}
