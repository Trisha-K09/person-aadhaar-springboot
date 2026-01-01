package com.first;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/aadhaar")
public class AadhaarController {
	@Autowired
	private AadhaarRepo repo;
	
	//1.Save
	@PostMapping
	public Aadhaar saveAadhaar(@RequestBody Aadhaar aadhaar) {
		return repo.save(aadhaar);
	}
	//2.Get by id
	@GetMapping("/{id}")
	public Aadhaar getByIdAadhaar(@PathVariable int id) {
		return repo.findById(id).orElse(null);
	}
	//3.Get all
	@GetMapping
	public List<Aadhaar> getAllAadhaar(){
		return repo.findAll();
	}
	//4.update
	@PutMapping("/{id}")
	public Aadhaar updateAadhaar(@PathVariable int id,@RequestBody Aadhaar a) {
		a.setAid(id);
		return repo.save(a);
	}
	@DeleteMapping("/{id}")
	public String deleteAadhaar(@PathVariable int id) {
		repo.deleteById(id);
		return "Aadhaar deleted";
	}

}
