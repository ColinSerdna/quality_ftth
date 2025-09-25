package com.rnum.app.activation.number.utils;

public class ReplaceCharacters {

	public static String replaceTheAccents(String input) {
		if (input == null) return null;
		return input
				.replace("á", "a")
				.replace("é", "e")
				.replace("í", "i")
				.replace("ó", "o")
				.replace("ú", "u")
				.replace("ñ", "n")
				.replace("Á", "A")
				.replace("É", "E")
				.replace("Í", "I")
				.replace("Ó", "O")
				.replace("Ú", "U")
				.replace("Ñ", "N");
	}
	
	public static String replaceSpecialCharacters(String input) {
		if (input == null) return null;
		return input.replaceAll("[@#%/\\-_,;:\\s]", "").toUpperCase();
	}
	
	public static String replaceSpecialCharactersPhone(String input) {
		if (input == null) return null;
		return input.replaceAll("[^0-9\\s]", "");
	}
	
	public static String replaceUnderscore(String input) {
		if (input == null) return null;
		return input
				.replace("_", "-")
				.replace("__", "-")
				.replace("___", "-")
				.replace("____", "-")
				.replace("--", "-");
	}
}