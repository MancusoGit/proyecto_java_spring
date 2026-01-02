package com.mancusoftware.apiPrueba.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mancusoftware.apiPrueba.entities.User;

@Repository
public interface IUserRepository extends CrudRepository<User, Long>{
}
