package com.proyecto.paitoEventos.service;

import com.proyecto.paitoEventos.entity.Usuario;
import com.proyecto.paitoEventos.repository.UsuarioRepository;

import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service

public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarTodos(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Integer id){
        return usuarioRepository.findById(id);
    }

    public Usuario registrar(Usuario usuario){
        //Añadir validaciones

        //1. Buscamos el correo y usamos .isEmpty() para saber si está libre
        if(usuarioRepository.findByCorreo(usuario.getCorreo()).isEmpty()){
            
            //si está vacío, significa que NADIE tiene ese correo. ¡es seguro guardarlo
            return usuarioRepository.save(usuario);
        }
        
        throw new RuntimeException("El correo ya está registrado");
    }

        // Busca el usuario por correo y comprueba que la contraseña coincida.
    public Usuario login(String correo, String password) {
        // Busca en la tabla 'usuarios'; si no existe el correo, lanza una excepción.
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        // Compara la contraseña recibida con la guardada en el objeto Usuario.
        if (!usuario.getPassword().equals(password)) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // Si todo coincide, devuelve el usuario encontrado.
        return usuario;
    }

}
