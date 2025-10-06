package fr.selfmed.products.services;

import fr.selfmed.products.dto.product.ProductComparison;
import fr.selfmed.products.dto.product.ProductRequest;
import fr.selfmed.products.dto.product.ProductResource;
import fr.selfmed.products.dto.product.ProductStatusRequest;
import fr.selfmed.products.persistence.models.Product;

import java.util.List;

public interface ProductService {

	List<ProductResource> findAll();

	Product findById(String id);

	void updateStatus(String productId, ProductStatusRequest status);

	void update(String productId, ProductRequest product);

	void delete(String productId);

	void create(ProductRequest product);

	List<ProductComparison> compare(String request);
}
