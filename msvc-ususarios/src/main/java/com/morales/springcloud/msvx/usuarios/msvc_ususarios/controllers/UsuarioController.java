package com.morales.springcloud.msvx.usuarios.msvc_ususarios.controllers;

import com.morales.springcloud.msvx.usuarios.msvc_ususarios.models.entity.Usuario;
import com.morales.springcloud.msvx.usuarios.msvc_ususarios.services.UsuarioSerivice;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class UsuarioController {
    @Autowired
    private UsuarioSerivice serivice;

    @GetMapping
    public List<Usuario> listar() {
        return serivice.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detaller(@PathVariable Long id) {
        Optional<Usuario> usuarioOptional = serivice.porId(id);
        if (usuarioOptional.isPresent()) {
            return ResponseEntity.ok(usuarioOptional.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    // @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> crear(@Valid @RequestBody Usuario usuario, BindingResult result) {

        if (result.hasErrors()){
            return validar (result);
        }

        if (!usuario.getEmail().isEmpty() && serivice.existsPorEmail(usuario.getEmail())){
            return ResponseEntity.badRequest().body(Collections
                    .singletonMap("mensaje", "Ya existe un usuario con ese correo electrónico!"));
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(serivice.guardar(usuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@Valid @RequestBody Usuario usuario, BindingResult result, @PathVariable Long id) {


        if (result.hasErrors()){
            return validar (result);
        }
        Optional<Usuario> o = serivice.porId(id);
        if (o.isPresent()) {
            Usuario ususarioDb = o.get();
            if (!usuario.getEmail().equalsIgnoreCase(ususarioDb.getEmail()) && serivice.porEmail(usuario.getEmail()).isPresent()){
                return ResponseEntity.badRequest().body(Collections
                        .singletonMap("mensaje", "Ya existe un usuario con ese correo electrónico!"));
            }
            ususarioDb.setNombre(usuario.getNombre());
            ususarioDb.setEmail(usuario.getEmail());
            ususarioDb.setPassword(usuario.getPassword());
            return ResponseEntity.status(HttpStatus.CREATED).body(serivice.guardar(serivice.guardar(ususarioDb)));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@Valid @RequestBody Usuario usuario, BindingResult result, @PathVariable Long id){
        Optional<Usuario> o = serivice.porId(id);
        if (o.isPresent()){
            serivice.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<Map<String, String>> validar(BindingResult result){
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(err -> {
            errores.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errores);
    }
}
