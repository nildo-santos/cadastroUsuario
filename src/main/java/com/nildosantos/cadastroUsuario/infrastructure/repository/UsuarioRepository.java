package com.nildosantos.cadastroUsuario.infrastructure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nildosantos.cadastroUsuario.infrastructure.entitys.Usuario;

import jakarta.transaction.Transactional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

	Optional<Usuario> findByEmail(String Email);
	
	
	@Transactional
	void deleteByEmail(String email);
}
