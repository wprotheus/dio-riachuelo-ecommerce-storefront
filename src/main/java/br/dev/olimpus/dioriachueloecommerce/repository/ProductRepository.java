package br.dev.olimpus.dioriachueloecommerce.repository;

import br.dev.olimpus.dioriachueloecommerce.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {

  List<ProductEntity> findByActiveTrueOrderByNameAsc();

}
