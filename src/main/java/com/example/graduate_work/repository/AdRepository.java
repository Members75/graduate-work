package com.example.graduate_work.repository;

import com.example.graduate_work.model.Ad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdRepository extends JpaRepository<Ad, Integer> {

    List<Ad> findByAuthorId(Integer authorId);
}