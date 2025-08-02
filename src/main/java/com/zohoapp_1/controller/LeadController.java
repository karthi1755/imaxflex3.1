package com.zohoapp_1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.zohoapp_1.entity.Contact;
import com.zohoapp_1.entity.Lead;
import com.zohoapp_1.services.ContactService;
import com.zohoapp_1.services.LeadService;
import com.zohoapp_1.utility.ZohoEmail;

@Controller
public class LeadController {
	@Autowired
	private LeadService leadserv;
	@Autowired
	private ContactService contactserv;
	@Autowired
	private ZohoEmail zohoemail;
	
	//http://localhost:8080/newlead
	@RequestMapping("/newlead")
	public String show() {
		
		return "newlead";
		
	}
	// http://localhost:8080/savelead
	@RequestMapping("/savelead")
	public String savelead(Lead lead,ModelMap model) {
		leadserv.saveLeadInfo(lead);
		zohoemail.sendEmail(lead.getEmailId(), "Welcome To our family", "Congrats You aRe the one From mIllions!!!!");  
		model.addAttribute("lead", lead);
		return "leadinfo";
	}
	@RequestMapping("/savecontact")
	public String savecontact(Contact contact,@RequestParam("id") long id) {
		contactserv.saveContactInfo(contact);
		leadserv.deleteOneLead(id);
		return "newlead";
	}
	
	// http://localhost:8080/listalllead
	@RequestMapping("/listalllead")
	public String listAllLeads(Lead lead,ModelMap model) {
		List <Lead> leads=leadserv.listAllLeadInfo(lead);
		model.addAttribute("leads", leads);
		//leadserv.deleteOneLead(id);
		return "listofleads";
		
		
	}
	// http://localhost:8080/listallcontact

	@RequestMapping("/listallcontact")
	public String listAllContact(Contact contact,ModelMap model) {
		List<Contact> contacts = contactserv.listallcontactdata(contact);
		model.addAttribute("contacts", contacts );
		
		return "listofcontacts";
		
	
		
		
	}
	
	

}
