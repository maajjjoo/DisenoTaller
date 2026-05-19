package com.biblioteca.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.biblioteca.model.Ejemplar;

@Repository
public interface EjemplarRepository extends MongoRepository<Ejemplar, String> {
}
