package com.eventpower.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.eventpower.entity.Charger;

public interface ChargerRepository extends CrudRepository<Charger, Long> {

    List<Charger> findByTitle(String title);

    Charger findById(long id);
}
