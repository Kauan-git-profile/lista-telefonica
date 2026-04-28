package com.CCunio.lista_telefonica.controller;


import com.CCunio.lista_telefonica.business.UsuarioService;
import com.CCunio.lista_telefonica.infrastructure.entitys.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/*
* Rest controller para dizer que é o padrão rest que está sendo usado
* Request define o padrão para as requisições no caso :
* localhost:8080/usuario
*/

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // post mapping para gravar dados
    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String telefone){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorTelefone(telefone));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorTelefone(@RequestParam String telefone){
        usuarioService.deletarUsuarioPorTelefone(telefone);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorTelefone(@RequestParam String telefone,
                                                 @RequestBody Usuario usuario){
        usuarioService.atualizarUsuarioPorTelefone(telefone, usuario);
        return ResponseEntity.ok().build();
    }

}
