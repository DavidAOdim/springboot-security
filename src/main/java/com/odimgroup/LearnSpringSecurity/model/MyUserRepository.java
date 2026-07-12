package com.odimgroup.LearnSpringSecurity.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MyUserRepository extends JpaRepository<MyUser, Long> {

    Optional<MyUser> findByUsername(String username); //sometimes user dne so we use optional
}
