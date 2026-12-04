package sn.unchk.coursunchk.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.unchk.coursunchk.dto.CreateProductDTO;
import sn.unchk.coursunchk.dto.ProductResponse;
import sn.unchk.coursunchk.entity.Product;
import sn.unchk.coursunchk.exception.ConflictException;
import sn.unchk.coursunchk.exception.NotFoundException;
import sn.unchk.coursunchk.mapper.ProductMapper;
import sn.unchk.coursunchk.repository.ProductRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public ProductResponse create(CreateProductDTO dto) {
        if (productRepository.existsByName(dto.name())) {
            throw new ConflictException("Un produit avec ce nom existe déjà");
        }
        Product product = new Product();
        apply(product, dto);
        return ProductMapper.toResponse(productRepository.save(product));
    }

    public Page<ProductResponse> getAll(Pageable pageable) {
        return productRepository.findAll(pageable).map(ProductMapper::toResponse);
    }

    public ProductResponse getById(Long id) {
        return ProductMapper.toResponse(findEntity(id));
    }

    @Transactional
    public ProductResponse update(Long id, CreateProductDTO dto) {
        Product product = findEntity(id);
        if (productRepository.existsByNameAndIdNot(dto.name(), id)) {
            throw new ConflictException("Un autre produit porte déjà ce nom");
        }
        apply(product, dto);
        return ProductMapper.toResponse(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.delete(findEntity(id));
        productRepository.flush(); // force la vérification des contraintes (produit déjà commandé)
    }

    private Product findEntity(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produit introuvable : " + id));
    }

    private void apply(Product product, CreateProductDTO dto) {
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setCategory(dto.category());
    }
}
