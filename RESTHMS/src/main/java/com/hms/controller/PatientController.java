package com.hms.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Doctor;
import com.hms.entity.Patient;
import com.hms.service.DoctorService;
import com.hms.service.PatientService;
@RestController
@RequestMapping("/hms/api/pa")
public class PatientController {
	private PatientService service;

	public PatientController(PatientService service) {
		super();
		this.service = service;
	}

		@PostMapping
		public ResponseEntity<?> savePatient(@RequestBody Patient patient){
			Patient obj = service.savePatient(patient);
			if(obj != null) {
				return new ResponseEntity<>("Doctor saved successfully", HttpStatus.ACCEPTED);
			}else {
				return new ResponseEntity<>("Error in saving Doctor", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		}
		
		@GetMapping
		public ResponseEntity<?> fetchAllData(){
			List<Patient> patList = service.fetchAllData();
			if(patList.isEmpty()) {
				return new ResponseEntity<>("No Data Found", HttpStatus.NO_CONTENT);
			}else {
				return new ResponseEntity<>(patList, HttpStatus.FOUND);
			}
		}
		
		@GetMapping ("{id}")
		public ResponseEntity<?> searchPatient(@PathVariable Integer id){
			Patient obj = service.searchPatient(id);
			if(obj.getId() != null) {
				return new ResponseEntity<>(obj, HttpStatus.OK);
			}else {
				return new ResponseEntity<>("Invalid Id", HttpStatus.BAD_REQUEST);
			}
		}
		
		@PutMapping
		public ResponseEntity<?> updatePatient(@RequestBody Patient patient){
			Patient obj = service.searchPatient(patient.getId());
			if(obj.getId() != null) {
				service.savePatient(patient);
				return new ResponseEntity<>("Updated Successfully", HttpStatus.FOUND);
			}else {
				return new ResponseEntity<>("Invalid Id", HttpStatus.BAD_REQUEST);
			}
		}
		
		@DeleteMapping("{id}")
		public ResponseEntity<?> deletePatient(@PathVariable Integer id){
			Patient obj = service.searchPatient(id);
			if(obj.getId() != null) {
				service.deletePatient(id);
				return new ResponseEntity<>("Deleted Successfully", HttpStatus.FOUND);
			}else {
				return new ResponseEntity<>("Invalid Id", HttpStatus.BAD_REQUEST);
			}
		}
	}
