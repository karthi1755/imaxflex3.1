package com.zohoapp_1.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.zohoapp_1.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>  {
 
}
