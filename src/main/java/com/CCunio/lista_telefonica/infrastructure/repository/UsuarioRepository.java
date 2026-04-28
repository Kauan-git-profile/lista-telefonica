package com.CCunio.lista_telefonica.infrastructure.repository;

import com.CCunio.lista_telefonica.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario, Integer> {
    Optional<Usuario> findByTelefone(String telefone);

    /*
        com o transactional caso aconteça algum erro
        ele não deleta o usuário
    */
    @Transactional
    void deleteByTelefone(String email);
}
