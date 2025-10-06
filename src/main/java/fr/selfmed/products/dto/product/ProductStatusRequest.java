package fr.selfmed.products.dto.product;

import fr.selfmed.products.consts.PRODUCT_STATUS;
import lombok.Data;

@Data
public class ProductStatusRequest {

	private PRODUCT_STATUS status;
}
