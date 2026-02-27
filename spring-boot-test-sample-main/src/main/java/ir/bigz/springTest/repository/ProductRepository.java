package ir.bigz.springTest.repository;

import ir.bigz.springTest.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> getProductByName(String name);

    @Override
    List<Product> findAll();
}
