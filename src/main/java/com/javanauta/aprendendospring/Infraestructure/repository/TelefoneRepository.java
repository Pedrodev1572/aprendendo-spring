package com.javanauta.aprendendospring.Infraestructure.repository;

import com.javanauta.aprendendospring.Infraestructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone,Long> {

}
