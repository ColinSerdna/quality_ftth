package com.rnum.app.query_service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rnum.app.query_service.dao.IVwQualityQueryDao;
import com.rnum.app.query_service.domain.VwQualityQuery;
import com.rnum.app.query_service.service.IVwQualityQueryService;
import com.rnum.app.query_service.utils.ExcelUtils;

@Service
public class VwQualityQueryImpl implements IVwQualityQueryService {

	@Autowired
	private IVwQualityQueryDao iDao;
	
	@Override
	@Transactional(readOnly = true)
	public Iterable<VwQualityQuery> iFindAll() {
		return this.iDao.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public List<VwQualityQuery> vwQualityQuery(List<String> ids) {
		return iDao.vwQualityQuery03(ids);
	}

	@Override
	@Transactional(readOnly = true)
	public List<VwQualityQuery> vwQualityQuery03(List<String> idPhones) {
		return iDao.vwQualityQuery03(idPhones);
	}

	@Override
	@Transactional(readOnly = true)
	public List<VwQualityQuery> vwQualityQuery04(List<String> idPhones) {
		return iDao.vwQualityQuery04(idPhones);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<VwQualityQuery> vwQualityQuery03Then04(List<String> idPhones) {

		List<VwQualityQuery> resultVw03 = this.iDao.vwQualityQuery03(idPhones);

		List<String> foundPhones = resultVw03.stream()
				.map(VwQualityQuery::getIdPhone)
				.distinct()
				.toList();

		List<String> remainingPhones = idPhones.stream()
				.filter(phone -> !foundPhones.contains(phone))
				.distinct()
				.toList();

		List<VwQualityQuery> resultVw04 =
				remainingPhones.isEmpty()
				? List.of(): this.iDao.vwQualityQuery04(remainingPhones);

		List<VwQualityQuery> combined = new ArrayList<>(resultVw03);
		combined.addAll(resultVw04);

		return combined;
	}

	@Override
	@Transactional(readOnly = true)
	public List<String> importPhonesFromExcel(InputStream inputStream) throws IOException {
		
		List<String> phones = new ArrayList<>();
		
		try(Workbook workbook = new XSSFWorkbook(inputStream)) {
			Sheet sheet =workbook.getSheetAt(0);
			List<CellRangeAddress> mergedRegions = sheet.getMergedRegions();
			
			for (Row row : sheet) {
				if (row.getRowNum() == 9) continue;
				String idPhone = ExcelUtils.getCellValueWithMergedSupport(sheet, row.getRowNum(), 3, mergedRegions);
				
				if (idPhone != null ) {
					idPhone = idPhone.trim();					
					if (!idPhone.isEmpty() && idPhone.length() == 10 && idPhone.matches("\\d{10}")) {					
						phones.add(idPhone);
					}
				}
				
			}
		}
		
		return phones;
	}
	
}