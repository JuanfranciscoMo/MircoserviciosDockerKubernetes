package com.morales.springcloud.msvx.usuarios.msvc_ususarios.services;

import com.morales.springcloud.msvx.usuarios.msvc_ususarios.models.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioSerivice {
    List<Usuario> listar();
    Optional<Usuario> porId(Long id);
    Usuario guardar(Usuario usuario);
    void eliminar(Long id);

    Optional<Usuario> porEmail(String email);
    boolean existsPorEmail(String email);
}
