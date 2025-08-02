package com.zohoapp_1.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zohoapp_1.entity.Contact;
import com.zohoapp_1.repository.ContactRepository;
@Service
public class ContactServiceImpl implements ContactService {

	@Autowired
	private ContactRepository contactRepo;
	@Override
	public void saveContactInfo(Contact contact) {

		contactRepo.save(contact);
		
	}
	@Override
	public List<Contact> listallcontactdata(Contact contact) {
		List<Contact> contacts = contactRepo.findAll();
		
		return contacts;
	}
	
}
