package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.interfaces.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        if (productRepository.findAll().isEmpty()) {
            productRepository.save(new DigitalProduct(
                    1L, "Powder", 140.60, "http://download.lk", 40));
            productRepository.save(new PhysicalProduct(
                    2L, "Cream", 250.88, 80, "3D"));
        }
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product product : productRepository.findAll()) {
            summaries.add(product.getSummary());
        }
        return summaries;
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct (Long id){
        productRepository.delete(id);
    }

    public List<Product> findByName(String name) {
        return productRepository.findAll().stream()
                .filter(product -> product.getName().toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }

}
