package com.MyFirstProjectDB.dao;

import org.springframework.data.repository.CrudRepository;

import com.MyFirstProjectDB.entities.User;

public interface UserRepository extends CrudRepository <User,Integer> {

}
