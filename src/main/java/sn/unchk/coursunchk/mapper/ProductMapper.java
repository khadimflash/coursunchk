package sn.unchk.coursunchk.mapper;

import sn.unchk.coursunchk.dto.ProductResponse;
import sn.unchk.coursunchk.entity.Product;

public final class ProductMapper {
    private ProductMapper() { }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(),
                product.getPrice(), product.getCategory());
    }
}
