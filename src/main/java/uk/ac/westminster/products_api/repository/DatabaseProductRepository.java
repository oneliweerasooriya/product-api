package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.interfaces.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DatabaseProductRepository implements ProductRepository {
    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1L);

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public Product save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }

        if (product.getId() == null) {
            product.setId(nextId.getAndIncrement());
        } else {
            nextId.updateAndGet(current -> Math.max(current, product.getId() + 1));
        }

        products.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        products.remove(id);
    }
}
