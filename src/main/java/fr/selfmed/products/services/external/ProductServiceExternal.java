package fr.selfmed.products.services.external;

import fr.selfmed.products.dto.product.ProductComparison;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

public class ProductServiceExternal {

	private final RestTemplate restTemplate;

	public ProductServiceExternal(RestTemplateBuilder restTemplateBuilder) {
		this.restTemplate = restTemplateBuilder.rootUri("https://api.self-med.fr/external").build();
	}

	public List<ProductComparison> getByRef(String name) {
		String uri = UriComponentsBuilder.fromPath("/products")
				.queryParam("ref", name)
				.toUriString();

		ResponseEntity<List<ProductComparison>> response = restTemplate.exchange(
				uri,
				HttpMethod.GET,
				null,
				new ParameterizedTypeReference<List<ProductComparison>>() {}
		);

		return response.getBody();
	}
}
