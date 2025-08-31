package com.aula.aula.services;

import com.aula.aula.models.Usuario;
import com.aula.aula.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){
        this.repository = repository;
    }

    public void salvaUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                ()-> new RuntimeException("email nao encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email){
        repository.deleteByEmail(email);
    }

    public void atualizarDadosPorID(Long id, Usuario usuario){
        Usuario usuarioEntity = repository.findById(Long.valueOf(id)).orElseThrow(() ->
                new RuntimeException("usuario nao encontrado"));

        Usuario usuarioAtualizado = Usuario.builder()
                .id(usuarioEntity.getId())
                .nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .sexo(usuario.getSexo() != null ? usuario.getSexo() : usuarioEntity.getSexo())
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }
}
