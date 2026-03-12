package com.RegisterCrudAppSwaggerJunitNew.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RegisterCrudAppSwaggerJunitNew.Entity.RegisterEntity;

@Repository
public interface RegisterRepository extends JpaRepository<RegisterEntity, Long>{

}
