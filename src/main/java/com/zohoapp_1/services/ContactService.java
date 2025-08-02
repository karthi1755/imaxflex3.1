package com.zohoapp_1.services;

import java.util.List;

import com.zohoapp_1.entity.Contact;

public interface ContactService {
	
	public void saveContactInfo(Contact contact);

	public List<Contact> listallcontactdata(Contact contact);
}
