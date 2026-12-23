package com.example.Spring_Data_REST;

import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, Long> {
    
    @RestResource(path = "/byType")
    public List<Compte> findByType(@Param("t") TypeCompte type);
}