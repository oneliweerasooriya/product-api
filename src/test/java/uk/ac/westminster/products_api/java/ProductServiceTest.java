package uk.ac.westminster.products_api.java;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.interfaces.ProductRepository;
import uk.ac.westminster.products_api.service.ProductService;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks // which class we gonna mock
    private ProductService service;


    @Test
    void shouldReturnProductWhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2)));
        Product product = service.getProductById(1L);
        assertEquals("E-book", product.getName());
        assertEquals(9.99, product.getPrice(), 0.01);
    }
    @Test
    void shouldThrowWhenProductNotFound() {
        when(repository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class, () -> service.getProductById(999L));
        verify(repository).findById(999L);
    }

    @Test
    void shouldSaveNewProduct(){
        DigitalProduct digitalProduct = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
        DigitalProduct newProduct = new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
        when(repository.save(digitalProduct)).thenReturn(newProduct);

        Product acturalDigitalProduct = service.addProduct(newProduct);


        assertEquals(newProduct.getName(),acturalDigitalProduct.getName());
        assertEquals(newProduct.getPrice(),acturalDigitalProduct.getPrice());
        verify(repository.save(digitalProduct));


    }

    
}
