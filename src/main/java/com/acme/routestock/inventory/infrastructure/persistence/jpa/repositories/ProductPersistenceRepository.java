package com.acme.routestock.inventory.infrastructure.persistence.jpa.repositories;

import com.acme.routestock.inventory.domain.model.valueobjects.Availability;
import com.acme.routestock.inventory.domain.model.valueobjects.StoreId;
import com.acme.routestock.inventory.infrastructure.persistence.jpa.entities.ProductPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductPersistenceRepository extends JpaRepository<ProductPersistenceEntity, Long> {

    List<ProductPersistenceEntity> findByStoreId(StoreId storeId);

    @Query("select p from ProductPersistenceEntity p where p.availability = :availability " +
            "and lower(p.name) like lower(concat('%', :name, '%'))")
    List<ProductPersistenceEntity> searchByNameAndAvailability(@Param("name") String name,
                                                               @Param("availability") Availability availability);
}
