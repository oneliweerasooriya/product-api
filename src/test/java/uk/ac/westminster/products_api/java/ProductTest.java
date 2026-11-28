package uk.ac.westminster.products_api.java;

import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    void shouldUpdate() {
        Product testMonitor = new PhysicalProduct(1L, "Monitor", 249.99, 5.4, "60x40");
        testMonitor.setPrice(349.99);

        assertNotNull(testMonitor.getPrice());
        assertEquals(349.99, testMonitor.getPrice(),0.01);



    }

    @Test
    void shouldReject(){
        Product testMonitor = new PhysicalProduct(1L, "Monitor", 249.99, 5.4, "60x40");

        assertThrows(IllegalArgumentException.class,() -> testMonitor.setPrice(-249.99));

    }




}
