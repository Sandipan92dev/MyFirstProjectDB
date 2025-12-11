package com.MyFirstProjectDB.dao;

import org.springframework.data.repository.CrudRepository;

import com.MyFirstProjectDB.entities.Orderrr;

public interface  orderRepo extends CrudRepository<Orderrr,Integer> {

}
