package com.example.demo.respostory;

import com.example.demo.Entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface userRespostory extends JpaRepository<userEntity, Long> {

    Optional<userEntity>   findByEmail(String email);

    @Override
    Optional<userEntity> findById(Long id);
}
