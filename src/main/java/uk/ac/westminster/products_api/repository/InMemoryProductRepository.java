package uk.ac.westminster.products_api.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.interfaces.ProductRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@Primary
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products = new LinkedHashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){}

    @Override
    public Product save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }

        if(product.getId()==null) {
            product.setId(nextId++);
        } else {
            nextId = Math.max(nextId, product.getId() + 1);
        }
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }


    @Override
    public List<Product> findAll() {

        return new ArrayList<>(products.values());
    }


    @Override
    public void delete(Long id) {
        products.remove(id);
    }
}
