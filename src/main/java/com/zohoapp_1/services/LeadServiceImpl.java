package com.zohoapp_1.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zohoapp_1.entity.Lead;
import com.zohoapp_1.repository.LeadRepository;
@Service
public class LeadServiceImpl implements LeadService{

	@Autowired
	private LeadRepository leadRepo;
	@Override
	public void saveLeadInfo(Lead lead) {
		
		leadRepo.save(lead);
		
	}
	@Override
	public void deleteOneLead(Long id) {
		
		leadRepo.deleteById(id); 
		
	}
	@Override
	public List<Lead>  listAllLeadInfo(Lead lead) {
		List<Lead> leads=leadRepo.findAll();
		return leads;
	}
	
	

	
}
