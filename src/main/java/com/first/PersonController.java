package com.first;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
public class PersonController {
	@Autowired 
	private PersonRepo personRepo;
	
	@Autowired
	private AadhaarRepo aadhaarRepo;
	
	//1.save
	@PostMapping("/save/{aadhaarId}")
	public Person savePerson(@RequestBody Person person,@PathVariable int aadhaarId) {
		Aadhaar aadhaar=aadhaarRepo.findById(aadhaarId).orElse(null);
		person.setAadhaar(aadhaar);
		return personRepo.save(person);
		
	}
     //2.Get by id
	@GetMapping("/{id}")
	public Person getByIdPerson(@PathVariable int id) {
		return personRepo.findById(id).orElse(null);	
	}
	//3.Get all
	@GetMapping
	public List<Person> getAllPerson(){
		return personRepo.findAll();
	}
	
	//4.update
    @PostMapping("/{id}")
    public Person updatePerson(@PathVariable int id,@RequestBody Person person) {
    	person.setPid(id);
    	return personRepo.save(person);
    }
    
    //5.delete
    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable int id) {
    	personRepo.deleteById(id);
    	return "Person deleted";
    }
	
 }





