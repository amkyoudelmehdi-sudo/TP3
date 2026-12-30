package net.mehdi.tpspringmvc.repository;

import net.mehdi.tpspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}