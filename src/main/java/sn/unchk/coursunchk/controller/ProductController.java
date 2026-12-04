package sn.unchk.coursunchk.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.unchk.coursunchk.dto.CreateProductDTO;
import sn.unchk.coursunchk.dto.ProductResponse;
import sn.unchk.coursunchk.services.ProductService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    // POST http://localhost:8080/api/v1/products
    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductDTO dto) {
        ProductResponse created = productService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // GET http://localhost:8080/api/v1/products?page=0&size=20&sort=name,asc
    @GetMapping
    public PagedModel<ProductResponse> getAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return new PagedModel<>(productService.getAll(pageable));
    }

    // GET http://localhost:8080/api/v1/products/{id}
    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    // PUT http://localhost:8080/api/v1/products/{id}
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody CreateProductDTO dto) {
        return productService.update(id, dto);
    }

    // DELETE http://localhost:8080/api/v1/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
