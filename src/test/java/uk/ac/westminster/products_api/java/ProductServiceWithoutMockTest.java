package uk.ac.westminster.products_api.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.InMemoryProductRepository;
import uk.ac.westminster.products_api.repository.interfaces.ProductRepository;
import uk.ac.westminster.products_api.service.ProductService;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductServiceWithoutMockTest {
    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp(){
        productRepository = new InMemoryProductRepository();
        productService = new ProductService(productRepository);
    }

    @Test
    void shouldReturnWhenFound(){
        productRepository.save(
                new DigitalProduct(null,"E-book",9.99,"/dl/1",4.2)
        );

//        Optional<Product> product = productService.getProductById(1L);

        DigitalProduct digitalProduct = (DigitalProduct) productService.getProductById(3L);
        assertEquals("E-book",digitalProduct.getName());
        assertEquals(9.99,digitalProduct.getPrice());
        assertEquals("/dl/1",digitalProduct.getDownloadUrl());
        assertEquals(4.2,digitalProduct.getFileSizeMB());

    }

    @Test
    void shouldThrowWhenProductNotFound() {
        assertThrows(ProductNotFoundException.class, () -> productService.getProductById(2L));
    }
}
