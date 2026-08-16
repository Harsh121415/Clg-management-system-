package com.harsh.collegemanagementsystem.repository;

import com.harsh.collegemanagementsystem.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByRegistrationId(String registrationId);
}