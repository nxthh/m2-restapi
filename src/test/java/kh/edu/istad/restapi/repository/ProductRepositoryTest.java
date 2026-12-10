package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProduct() {
        List<Product> products = productRepository.findAvailableProducts(
                true,
                10
        );

        products.forEach(product -> {
            IO.println("Product found: " + product.getId() + " - " + product.getName()  );
        });
    }
}
