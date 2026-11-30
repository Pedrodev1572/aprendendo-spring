package com.javanauta.aprendendospring.Infraestructure.repository;

import com.javanauta.aprendendospring.Infraestructure.entity.Usuario;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

   boolean existsByEmail(String email);

   Optional<Usuario> findByemail(String email);

   Optional<Usuario> findByEmail(String email);

   @Transactional
   void deleteByEmail(String email);


}
