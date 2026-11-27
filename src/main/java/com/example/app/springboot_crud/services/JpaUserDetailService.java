package com.example.app.springboot_crud.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.springboot_crud.entities.User;
import com.example.app.springboot_crud.repositories.UserRepository;

@Service 
public class JpaUserDetailService implements UserDetailsService {

    @Autowired 
    private UserRepository repository;

    @Override
    @Transactional(readOnly = true)//sirve para indicarle al sistema que un método (o toda una clase) solo va a realizar consultas de lectura en la base de datos y que no hará ninguna operación de escritura (INSERT, UPDATE o DELETE) 
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1. Buscamos al usuario en la base de datos usando tu repositorio.  
       Optional<User> userOptional = repository.findByUsername(username);

        // Si no existe, usamos 'throw' para disparar la excepción que Spring Security espera. 
       if(userOptional.isEmpty()){
        throw new UsernameNotFoundException(String.format("Username %s no existe en el sistema", username));
       }

       User user = userOptional.orElseThrow();

        //Convertimos los roles de tu entidad a las autoridades (SimpleGrantedAuthority) que entiende Spring Security.
        // (Asumiendo que la entidad User tiene una lista o set de roles/roles con nombre)
       List<GrantedAuthority> authorities = new ArrayList<>();
       authorities = user.getRoles().stream()
        .map(role -> new SimpleGrantedAuthority(role.getName()))
        .collect(Collectors.toList());

         // 3. Retornamos el objeto UserDetails (usando la clase interna User de Spring Security).
        // Este objeto contiene el username, password, si está activo y sus permisos/roles.

        return new org.springframework.security.core.userdetails.User(user.getUsername(), 
            user.getPassword(), 
            user.isEnabled(),
            true,true,true,authorities);
    }

}
