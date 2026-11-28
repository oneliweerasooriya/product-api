package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ProductsApiApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void digitalProductAppliesTheFullDiscount() {
		DigitalProduct product = new DigitalProduct(
				1L, "Powder", 100.0, "http://download.lk", 40);

		product.applyDiscount(0.30);

		assertEquals(70.0, product.getDiscountedPrice());
	}

	@Test
	void physicalProductCapsTheDiscountAtTwentyPercent() {
		PhysicalProduct product = new PhysicalProduct(
				2L, "Cream", 100.0, 80, "3D");

		product.applyDiscount(0.30);

		assertEquals(80.0, product.getDiscountedPrice());
	}

	@Test
	void subclassesOverrideTheirSummaries() {
		DigitalProduct digital = new DigitalProduct(
				1L, "Powder", 100.0, "http://download.lk", 40);
		PhysicalProduct physical = new PhysicalProduct(
				2L, "Cream", 100.0, 80, "3D");

		assertEquals("Digital: Powder | Download: http://download.lk", digital.getSummary());
		assertEquals("Physical: Cream | Dimensions: 3D", physical.getSummary());
	}

}
