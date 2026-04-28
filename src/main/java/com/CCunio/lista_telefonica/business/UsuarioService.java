package com.CCunio.lista_telefonica.business;

import com.CCunio.lista_telefonica.infrastructure.entitys.Usuario;
import com.CCunio.lista_telefonica.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service

public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorTelefone(String telefone){
        return repository.findByTelefone(telefone).orElseThrow(
                () -> new RuntimeException("Telefone não encontrado")
        );
    }

    public void deletarUsuarioPorTelefone(String telefone){
        repository.deleteByTelefone(telefone);
    }

    public void atualizarUsuarioPorTelefone(String telefone, Usuario usuario){
        Usuario usuarioEntity = buscarUsuarioPorTelefone(telefone);
        Usuario usuarioAtualizado = Usuario.builder()
                .telefone(usuario.getTelefone() != null ? usuario.getTelefone() : usuarioEntity.getTelefone())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(usuarioAtualizado);

    }

}
