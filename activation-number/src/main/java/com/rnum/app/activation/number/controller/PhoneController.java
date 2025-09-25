package com.rnum.app.activation.number.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.rnum.app.activation.number.domain.Phone;
import com.rnum.app.activation.number.service.IPhoneService;

import jakarta.validation.Valid;

@RestController
public class PhoneController {

	private static final Logger LOG = LoggerFactory.getLogger(PhoneController.class);

	@Autowired
	private IPhoneService iService;

	@GetMapping("/phones")
	public ResponseEntity<?> index() {
		LOG.info("Running: index***");
		return ResponseEntity.ok().body(this.iService.iFindAll());
	}

	@GetMapping("/phones/pageable")
	public ResponseEntity<?> indexPage(Pageable pageable) {
		LOG.info("Running: index pageable***");
		return ResponseEntity.ok().body(this.iService.iFindAllPage(pageable));
	}

	@GetMapping("/phones/{id}")
	public ResponseEntity<?> filterById(@PathVariable("idPhone") String id) {
		LOG.info("Running: filter by id***");
		Optional<Phone> optional = this.iService.iFindById(id);
		if (optional.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(optional.get());
	}

	@PostMapping("/phones")
	public ResponseEntity<?> created(@Valid @RequestBody Phone phone, BindingResult bindingResult) {
		LOG.info("Running: created**");
		if (bindingResult.hasErrors()) {
			return this.validate(bindingResult);
		}
		Phone phoneDb = this.iService.iSave(phone);
		return ResponseEntity.status(HttpStatus.CREATED).body(phoneDb);
	}
	
	@PutMapping("/phones/{id}")
	public ResponseEntity<?> update(@Valid @RequestBody Phone phone, BindingResult bindingResult, @PathVariable String id) {
		
		LOG.info("Running: update**");
		
		if (bindingResult.hasErrors()) {
			return this.validate(bindingResult);
		}
		
		Optional<Phone> optional = this.iService.iFindById(id);
		if (optional.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		Phone phoneDB = optional.get();
		phoneDB.setArea(phone.getArea());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(this.iService.iSave(phoneDB));
	}
	
	@DeleteMapping("/phones/{id}")
	public ResponseEntity<?> delete(@PathVariable String id) {
		LOG.info("Running: delete**");
		this.iService.iDeleteById(id);
		return ResponseEntity.noContent().build();
	}
	
    @PostMapping("/upload")
    public ResponseEntity<?> uploadPhonesFromExcel(@RequestParam("file") MultipartFile file,
    		@RequestParam("attendedMail") String attendedMail) {
    	LOG.info("Running: upload phones from excel: " + attendedMail);
    	
        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".xlsx")) {
            return ResponseEntity.badRequest().body("You must upload a valid Excel file (.xlsx)");
        }

        try (InputStream inputStream = file.getInputStream()) {
            List<Phone> importedPhones = this.iService.importPhonesFromExcel(inputStream, attendedMail);

            if (importedPhones.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No valid records were imported");
            }

            return ResponseEntity.ok(importedPhones);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing Excel file: " + e.getMessage());
        }
    }

	private ResponseEntity<?> validate(BindingResult bindingResult) {
		LOG.info("Running: validate***");
		Map<String, Object> mistakes = new HashMap<>();
		bindingResult.getFieldErrors().forEach(err -> {
			mistakes.put(err.getField(), " The field: " + err.getField() + " " + err.getDefaultMessage());
		});
		return ResponseEntity.badRequest().body(mistakes);
	}
}