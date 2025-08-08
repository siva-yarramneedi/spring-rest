package com.abhishekvermaa10.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhishekvermaa10.exception.OwnerNotFoundException;
import com.abhishekvermaa10.service.OwnerService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("/owners")
@RestController
public class OwnerController {
	
	private final OwnerService ownerService;
	
	
	@PostMapping
	public ResponseEntity<String> saveOwner() {
		String response = ownerService.saveOwner();
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	
	@GetMapping
	public String findOwner() {
		try {
			return ownerService.findOwner();
		} catch (OwnerNotFoundException e) {
			return e.getMessage();
		}
	}

	
	@PutMapping
	public String updateOwner() {
		try {
			return ownerService.updateOwner();
		} catch (OwnerNotFoundException e) {
			return e.getMessage();
		}
	}

	
	@PatchMapping
	public String updatePetDetails() {
		try {
			return ownerService.updatePetDetails();
		} catch (OwnerNotFoundException e) {
			return e.getMessage();
		}
	}

	
	@DeleteMapping
	public String deleteOwner() {
		try {
			return ownerService.deleteOwner();
		} catch (OwnerNotFoundException e) {
			return e.getMessage();
		}
	}

	
	@GetMapping("/all")
	public String findAllOwners() {
		return ownerService.findAllOwners();
	}

}
