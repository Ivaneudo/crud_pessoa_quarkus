package com.centauro.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.inject.Singleton;

import java.util.UUID;

import com.centauro.entity.Pessoa;

@Singleton
public class RepositoryPessoas implements PanacheRepositoryBase<Pessoa, UUID> {

}
