package com.zohoapp_1.services;

import java.util.List;

import com.zohoapp_1.entity.Lead;

public interface LeadService {

	public void saveLeadInfo(Lead lead);
	
	public void deleteOneLead (Long id);
	
	public  List<Lead> listAllLeadInfo(Lead lead);
	

}
