package com.rnum.app.activation.number.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;

import java.util.List;

public class ExcelUtils {

	public static String getCellValueWithMergedSupport(Sheet sheet, int row, int col,
			List<CellRangeAddress> mergedRegions) {
		for (CellRangeAddress range : mergedRegions) {
			if (range.isInRange(row, col)) {
				Row mergedRow = sheet.getRow(range.getFirstRow());
				if (mergedRow != null) {
					Cell mergedCell = mergedRow.getCell(range.getFirstColumn());
					return getCellValue(mergedCell);
				}
			}
		}

		Row currentRow = sheet.getRow(row);
		if (currentRow != null) {
			Cell cell = currentRow.getCell(col);
			return getCellValue(cell);
		}

		return null;
	}

	public static String getCellValue(Cell cell) {
		if (cell == null)
			return null;

		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			if (DateUtil.isCellDateFormatted(cell)) {
				return cell.getDateCellValue().toString();
			} else {
				double value = cell.getNumericCellValue();
				if (value == (long) value) {
					return String.valueOf((long) value);
				} else {
					return String.valueOf(value);
				}
			}
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case FORMULA:
			return cell.getCellFormula();
		case BLANK:
			return null;
		default:
			return null;
		}
	}
}