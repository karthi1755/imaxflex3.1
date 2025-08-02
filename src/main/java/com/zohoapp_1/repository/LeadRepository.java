package com.zohoapp_1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zohoapp_1.entity.Lead;

public interface LeadRepository extends JpaRepository<Lead, Long> {

}
