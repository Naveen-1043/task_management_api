package com.therajverma.task.manager.api.repository;

import com.therajverma.task.manager.api.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

     Optional<Role> findByName(String name);

}