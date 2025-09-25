package com.rnum.app.activation.number.impl;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rnum.app.activation.number.constant.PhoneConstant;
import com.rnum.app.activation.number.dao.IPhoneDao;
import com.rnum.app.activation.number.domain.Phone;
import com.rnum.app.activation.number.service.IPhoneService;
import com.rnum.app.activation.number.utils.ExcelUtils;
import com.rnum.app.activation.number.variable.SelfIncrementingService;

@Service
public class PhoneImpl implements IPhoneService {

	@Autowired
	private IPhoneDao iDao;
	
	@Autowired
	private SelfIncrementingService selfIncrement;

	@Override
	@Transactional(readOnly = true)
	public Iterable<Phone> iFindAll() {
		return this.iDao.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Page<Phone> iFindAllPage(Pageable pageable) {
		return this.iDao.findAll(pageable);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Phone> iFindById(String id) {
		return this.iDao.findById(id);
	}

	@Override
	@Transactional
	public Phone iSave(Phone phone) {
		if (this.iDao.existsById(phone.getIdPhone())) {
			throw new IllegalArgumentException("The phone already exists: " + phone.getIdPhone());
		}
		return this.iDao.save(phone);
	}

	@Override
	@Transactional
	public void iDeleteById(String id) {
		this.iDao.deleteById(id);
	}

	@Override
	@Transactional
	public List<Phone> importPhonesFromExcel(
			InputStream inputStream,
			String attendedMail) throws IOException {

		String auxBookshop = null;
		String auxBookshopSubstring = null;
		
		List<Phone> phones = new ArrayList<>();
		List<String> phonesCSV = new ArrayList<>();
		
		try (Workbook workbook = new XSSFWorkbook(inputStream)) {
			Sheet sheet = workbook.getSheetAt(0);
			List<CellRangeAddress> mergedRegions = sheet.getMergedRegions();
			
			for (Row row : sheet) {
				if (row.getRowNum() == 9) continue;
				
				String idPhone = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 3, mergedRegions);
				String bookshop = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 2, mergedRegions);
				String division = ExcelUtils.getCellValueWithMergedSupport(sheet, 3, 2, mergedRegions);
				String subaddress = ExcelUtils.getCellValueWithMergedSupport(sheet, 3, 5, mergedRegions);
				String area = ExcelUtils.getCellValueWithMergedSupport(sheet, 3, 9, mergedRegions);
				String originTerminal = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 5, mergedRegions);
				String destinationTerminal = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 6, mergedRegions);
				String applicant = ExcelUtils.getCellValueWithMergedSupport(sheet, 5, 7, mergedRegions);
				String justification = ExcelUtils.getCellValueWithMergedSupport(sheet, 7, 2, mergedRegions);
				String authorizes = ExcelUtils.getCellValueWithMergedSupport(sheet, 7, 6, mergedRegions);
				String signatureNumber = ExcelUtils.getCellValueWithMergedSupport(sheet, 7, 9, mergedRegions);
				String folioN24 = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 1, mergedRegions);
				String powerRx = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 4, mergedRegions);
				String originTerminalCoodinates = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 7, mergedRegions);
				String destinationTerminalCoordinates = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 8, mergedRegions);
				String serviceDeliveryCoordinates = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 9, mergedRegions);
				
				if (idPhone != null) {
				    idPhone = idPhone.trim();

				    if (!idPhone.isEmpty() && idPhone.length() == 10 && idPhone.matches("\\d{10}")) {
				        if (!this.iDao.existsById(idPhone)) {
				        	
				            Phone phone = new Phone();
				           
				            phone.setIdPhone(idPhone);
				            phone.setDatabaseUser(PhoneConstant.getDatabaseUser());
				            
				            phone.setBookshop(bookshop);
				            auxBookshop = phone.getBookshop();
				            auxBookshopSubstring = auxBookshop.substring(0, 2);
				            
				            phone.setAttendedMail(attendedMail);
				            
				            phone.setDivision(division);
				            phone.setSubaddress(subaddress);
				            phone.setArea(area);
				            phone.setOriginTerminal(originTerminal);
				            phone.setDestinationTerminal(destinationTerminal);
				            phone.setApplicant(applicant);
				            phone.setRequestType(PhoneConstant.getRequestType());
				            phone.setJustification(justification);
				            phone.setAuthorizes(authorizes);
				            phone.setSignatureNumber(signatureNumber);
				            phone.setFolioN24(folioN24);
				            phone.setPowerRx(powerRx);
				            phone.setOriginTerminalCoodinates(originTerminalCoodinates);
				            phone.setDestinationTerminalCoordinates(destinationTerminalCoordinates);
				            phone.setServiceDeliveryCoordinates(serviceDeliveryCoordinates);
				            
				            phones.add(phone);
				            phonesCSV.add(idPhone);
				        }
				    }
				}
			}
		}
		
		LocalDate localDate = LocalDate.now();
		int year = localDate.getYear();
		int month = localDate.getMonthValue();
		String monthName = localDate.getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "ES")).toUpperCase();
		int day = localDate.getDayOfMonth();
		String monthFormatter = String.format("%02d", month);
		String dayFormatter = String.format("%02d", day);
		
		String pathWithoutExtension = "C:\\Users\\dell\\Documents\\RCA\\Queries\\rnum\\practice\\Office\\reset variables\\Fronted\\"
		+ year + "\\" + monthFormatter + " " + monthName + "\\" + dayFormatter + "\\";
		String extension = ".csv";
		
		Files.createDirectories(Paths.get(pathWithoutExtension));
		
		// increase
		int selfIncrementingService = this.selfIncrement.selfIncrementingService(auxBookshop);
		String consecutive = String.valueOf(selfIncrementingService);
		if (consecutive.length() == 1) {
			consecutive = "0" + consecutive;
		}
		
		DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyMMdd");
		String formattedDate = LocalDate.now().format(timeFormatter);
		
		String fileName = auxBookshopSubstring + formattedDate + consecutive + extension;
		Path outputPath = Paths.get(pathWithoutExtension + fileName);

		try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
	        // writer.write("Id Phone");
	        // writer.newLine();
	        for (String id : phonesCSV) {
	            writer.write(id);
	            writer.newLine();
	        }
	    }
		
		return (List<Phone>) this.iDao.saveAll(phones);
	}
	
}