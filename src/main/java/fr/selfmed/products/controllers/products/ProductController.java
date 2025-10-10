package fr.selfmed.products.controllers.products;

import fr.selfmed.products.dto.product.ProductComparison;
import fr.selfmed.products.dto.product.ProductRequest;
import fr.selfmed.products.dto.product.ProductResource;
import fr.selfmed.products.dto.product.ProductStatusRequest;
import fr.selfmed.products.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	public ResponseEntity<List<ProductResource>> findAll() {
		return new ResponseEntity<>(this.productService.findAll(), HttpStatus.OK);
	}

	@GetMapping("/compare")
	public ResponseEntity<List<ProductComparison>> compare(@RequestParam String ref) {
		return new ResponseEntity<>(this.productService.compare(ref), HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<Boolean> create(@RequestBody @Valid ProductRequest product) {
		this.productService.create(product);
		return new ResponseEntity<>(true, HttpStatus.CREATED);
	}

	// TODO remplacer par un patch
	@PutMapping("/{productId}/update-status")
	public ResponseEntity<?> updateStatus(@PathVariable String productId, @RequestBody ProductStatusRequest status) {
		this.productService.updateStatus(productId, status);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@PutMapping("/{productId}")
	public ResponseEntity<?> update(@PathVariable String productId, @RequestBody @Valid ProductRequest product) {
		this.productService.update(productId, product);
		return new ResponseEntity<>(true, HttpStatus.OK);
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<?> delete(@PathVariable String productId) {
		this.productService.delete(productId);
		return new ResponseEntity<>(true, HttpStatus.OK);
	}

}
