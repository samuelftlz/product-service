package br.edu.catolica.product_service.service;

import br.edu.catolica.product_service.dto.ProductRequest;
import br.edu.catolica.product_service.dto.ProductResponse;
import br.edu.catolica.product_service.exception.InsufficientStockException;
import br.edu.catolica.product_service.exception.ProductNotFoundException;
import br.edu.catolica.product_service.model.Product;
import br.edu.catolica.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public void createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .skuCode(productRequest.skuCode())
                .quantity(productRequest.quantity())
                .build();

        productRepository.save(product);
        log.info("Produto {} salvo com sucesso", product.getId());
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();

        return products.stream()
                .map(this::mapToProductResponse)
                .toList();
    }


    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado com ID: " + id));
        return mapToProductResponse(product);
    }

    @Transactional
    public void updateProduct(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Não foi possível atualizar. ID não encontrado: " + id));

        product.setName(productRequest.name());
        product.setDescription(productRequest.description());
        product.setPrice(productRequest.price());

        productRepository.save(product);
        log.info("Produto {} atualizado com sucesso.", id);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Não foi possível deletar. ID não encontrado: " + id);
        }
        productRepository.deleteById(id);
        log.info("Produto {} removido com sucesso.", id);
    }

    @Transactional
    public void reduceStock(Long id, Integer quantityToReduce) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado: " + id));

        if (product.getQuantity() < quantityToReduce) {
            throw new InsufficientStockException("Stock insuficiente para o produto: " + product.getName());
        }

        product.setQuantity(product.getQuantity() - quantityToReduce);
        productRepository.save(product);
        log.info("Stock do produto {} reduzido em {}. Novo saldo: {}", id, quantityToReduce, product.getQuantity());
    }

    public List<ProductResponse> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return productRepository.findByPriceBetween(min, max)
                .stream()
                .map(this::mapToProductResponse)
                .toList();
    }

    private ProductResponse mapToProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getSkuCode(),
                product.getQuantity()
        );
    }
}