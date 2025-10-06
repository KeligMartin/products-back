package fr.selfmed.products.config;

import fr.selfmed.products.persistence.repositories.ProductRepository;
import fr.selfmed.products.services.ProductService;
import fr.selfmed.products.services.external.ProductServiceExternal;
import fr.selfmed.products.services.mysql.ProductServiceMySQL;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductConfig {

	private final ProductRepository productRepository;

	public ProductConfig(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Bean
	public ProductService productService(ProductServiceExternal productServiceExternal) {
		return new ProductServiceMySQL(productRepository, productServiceExternal);
	}

	@Bean
	ProductServiceExternal productServiceExternal(RestTemplateBuilder restTemplateBuilder) {
		return new ProductServiceExternal(restTemplateBuilder);
	}
}
