package com.rnum.app.query_service.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.rnum.app.query_service.service.IVwQualityQueryService;

@RestController
public class VwQualityQueryController {

	private static final Logger LOG = LoggerFactory.getLogger(VwQualityQueryController.class);

	@Autowired
	private IVwQualityQueryService iService;
	
	@GetMapping("/vw-03")
	public ResponseEntity<?> indexVw03() {
		this.LOG.info("Running: vw_quality_query_dan03***");
		return ResponseEntity.ok().body(this.iService.iFindAll());
	}

	@PostMapping("/vw-00")
	public ResponseEntity<?> filterByVw00(@RequestBody List<String> ids) {
		this.LOG.info("Running: vw_quality_query_dan00***");
		return ResponseEntity.ok(this.iService.vwQualityQuery(ids));
	}

	@PostMapping("/vw-03")
	public ResponseEntity<?> filterByVw03(@RequestBody List<String> ids) {
		this.LOG.info("Running: vw_quality_query_dan03***");
		return ResponseEntity.ok(this.iService.vwQualityQuery03(ids));
	}

	@PostMapping("/vw-04")
	public ResponseEntity<?> filterByVw04(@RequestBody List<String> ids) {
		this.LOG.info("Running: vw_quality_query_dan04***");
		return ResponseEntity.ok(this.iService.vwQualityQuery04(ids));
	}

	@CrossOrigin(origins = "http://127.0.0.1:5500")
	@PostMapping("/upload-{version}")
	public ResponseEntity<?> uploatPhonesFromExcelVwVariable(
			@PathVariable("version") String version,
			@RequestParam("file") MultipartFile file) {
		
		LOG.info("Running: upload phones from excel: " +  version);
		
		if (file.isEmpty() || !file.getOriginalFilename().endsWith(".xlsx")) {
			return ResponseEntity.badRequest().body("You must upload a valid Excel file (.xlsx)");
		}
		
		try (InputStream inputStream = file.getInputStream()) {
			List<String> importedPhones = this.iService.importPhonesFromExcel(inputStream);
			if (importedPhones.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No valid records were imported");
			}
			switch(version.toLowerCase()) {
				case "vw-03":
					return ResponseEntity.ok(this.iService.vwQualityQuery03(importedPhones));
				case "vw-04":
					return ResponseEntity.ok(this.iService.vwQualityQuery04(importedPhones));
				case "vw-03-04":
				    return ResponseEntity.ok(this.iService.vwQualityQuery03Then04(importedPhones));
				default:
					return ResponseEntity.badRequest().body("Unsupported version: " + version);
			}
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error processing Excel file: " + e.getMessage());
		}
	}
}