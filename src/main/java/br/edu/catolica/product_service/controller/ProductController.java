package br.edu.catolica.product_service.controller;

import br.edu.catolica.product_service.dto.ProductRequest;
import br.edu.catolica.product_service.dto.ProductResponse;
import br.edu.catolica.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createProduct(@RequestBody ProductRequest productRequest) {
        productService.createProduct(productRequest);
        return "Produto criado com sucesso!";
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }


    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }


    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest) {
        productService.updateProduct(id, productRequest);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Produto deletado com sucesso";
    }



    @GetMapping("/filter")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getByPriceRange(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return productService.getProductsByPriceRange(min, max);
    }

    @PutMapping("/reduce-quantity/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void reduceQuantity(@PathVariable Long id, @RequestParam Integer quantity) {
        productService.reduceStock(id, quantity);
    }
}