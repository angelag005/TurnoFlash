package com.turnoflash.demo.service;

import com.turnoflash.demo.model.Usuarios;
import com.turnoflash.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuarios> listar() {
        return repository.findAll();
    }

    public Optional<Usuarios> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    public Usuarios guardar(Usuarios usuario) {
        return repository.save(usuario);
    }

    public Usuarios actualizar(Integer id, Usuarios usuario) {

        Usuarios existente = repository.findById(id)
                .orElseThrow();

        existente.setNombre(usuario.getNombre());
        existente.setDocumento(usuario.getDocumento());
        existente.setTelefono(usuario.getTelefono());
        existente.setCorreo(usuario.getCorreo());
        existente.setContrasena(usuario.getContrasena());
        existente.setRol(usuario.getRol());
        existente.setEstado(usuario.getEstado());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}