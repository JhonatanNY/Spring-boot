package com.example.app.springboot_crud.repositories;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.example.app.springboot_crud.entities.Role;
import java.util.List;


public interface RoleRepository extends CrudRepository<Role, Long> {

    Optional<Role> findByName(String name);
}
