package com.example.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.LoanDTO;
import com.example.repo.LoanService;

@Controller
public class LoanController {
	@Autowired
	LoanService loanRepo;
	@PostMapping("/insert")
	public LoanDTO insert(LoanDTO loan) {
		loanRepo.save(loan);
		return loan;
	}
	
	public LoanDTO getData(int id) {
		Optional<LoanDTO> byId = loanRepo.findById(id);
		if(byId.isPresent()) {
			return byId.get();
		}
		return null;
	}
	
}
