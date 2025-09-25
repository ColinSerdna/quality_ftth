package com.rnum.app.activation.number.domain;

import java.util.Date;

import com.rnum.app.activation.number.utils.ReplaceCharacters;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cat_mig_fo_sistemas")
public class Phone {

	@Id
	@Column(name = "telefono", nullable = false, unique = true)
	@NotEmpty
	@Size(min = 10, max = 10)
	private String idPhone;
	
	@Column(name = "usuario")
	private String databaseUser;

	@Column(name = "fecha")
	@Temporal(TemporalType.TIMESTAMP)
	private Date currentDate;

	@PrePersist
	public void prePersist() {
		this.currentDate = new Date();
	}

	@Column(name = "libreria")
	private String bookshop;
	private String division;
	@Column(name = "subdireccion")
	private String subaddress;
	private String area;
	@Column(name = "terminal_origen")
	private String originTerminal;
	@Column(name = "terminal_destino")
	private String destinationTerminal;
	@Column(name = "solicitante")
	private String applicant;
	@Column(name = "atendio_correo")
	private String attendedMail;
	@Column(name = "solicitudes")
	private String requestType;
	@Column(name = "reactivacion_candado")
	private String padlockReactivation;
	@Column(name = "justificacion")
	private String justification;
	@Column(name = "autoriza")
	private String authorizes;
	@Column(name = "num_firma")
	private String signatureNumber;
	@Column(name = "folio_n24")
	private String folioN24;
	@Column(name = "potencia_rx")
	private String powerRx;
	@Column(name = "coordenadas_terminal_origen")
	private String originTerminalCoodinates;
	@Column(name = "coordenadas_terminal_destino")
	private String destinationTerminalCoordinates;
	@Column(name = "coordenadas_entrega_del_servicio")
	private String serviceDeliveryCoordinates;

	public Phone() {
	}

	public Phone(@Pattern(regexp = "\\d{10}", message = "The number must have exactly 10 digits") String idPhone,
			String databaseUser, Date currentDate, String bookshop, String division, String subaddress, String area,
			String originTerminal, String destinationTerminal, String applicant, String attendedMail) {
		super();
		this.idPhone = idPhone;
		this.databaseUser = databaseUser;
		this.currentDate = currentDate;
		this.bookshop = bookshop;
		this.division = division;
		this.subaddress = subaddress;
		this.area = area;
		this.originTerminal = originTerminal;
		this.destinationTerminal = destinationTerminal;
		this.applicant = applicant;
		this.attendedMail = attendedMail;
	}
			
	public String getIdPhone() {
		return idPhone;
	}

	public void setIdPhone(String idPhone) {
		this.idPhone = ReplaceCharacters.replaceSpecialCharactersPhone(idPhone);
	}

	public String getDatabaseUser() {
		return databaseUser;
	}

	public void setDatabaseUser(String databaseUser) {
		this.databaseUser = databaseUser;
	}

	public Date getCurrentDate() {
		return currentDate;
	}

	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}

	public String getBookshop() {
		return bookshop;
	}

	public void setBookshop(String bookshop) {
		this.bookshop = bookshop;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = ReplaceCharacters.replaceUnderscore(division);
	}

	public String getSubaddress() {
		return subaddress;
	}

	public void setSubaddress(String subaddress) {
		this.subaddress = ReplaceCharacters.replaceUnderscore(subaddress);
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = ReplaceCharacters.replaceUnderscore(area);
	}

	public String getOriginTerminal() {
		return originTerminal;
	}

	public void setOriginTerminal(String originTerminal) {
		this.originTerminal = ReplaceCharacters.replaceSpecialCharacters(originTerminal);
	}

	public String getDestinationTerminal() {
		return destinationTerminal;
	}

	public void setDestinationTerminal(String destinationTerminal) {
		this.destinationTerminal = ReplaceCharacters.replaceSpecialCharacters(destinationTerminal);
	}

	public String getApplicant() {
		return applicant;
	}

	public void setApplicant(String applicant) {
		this.applicant = ReplaceCharacters.replaceTheAccents(applicant);
	}

	public String getAttendedMail() {
		return attendedMail;
	}

	public void setAttendedMail(String attendedMail) {
		this.attendedMail = attendedMail;
	}	
	
	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getPadlockReactivation() {
		return padlockReactivation;
	}

	public void setPadlockReactivation(String padlockReactivation) {
		this.padlockReactivation = padlockReactivation;
	}

	public String getJustification() {
		return justification;
	}

	public void setJustification(String justification) {
		this.justification = justification;
	}

	public String getAuthorizes() {
		return authorizes;
	}

	public void setAuthorizes(String authorizes) {
		this.authorizes = authorizes;
	}

	public String getSignatureNumber() {
		return signatureNumber;
	}

	public void setSignatureNumber(String signatureNumber) {
		this.signatureNumber = signatureNumber;
	}

	public String getFolioN24() {
		return folioN24;
	}

	public void setFolioN24(String folioN24) {
		this.folioN24 = folioN24;
	}

	public String getPowerRx() {
		return powerRx;
	}

	public void setPowerRx(String powerRx) {
		this.powerRx = powerRx;
	}

	public String getOriginTerminalCoodinates() {
		return originTerminalCoodinates;
	}

	public void setOriginTerminalCoodinates(String originTerminalCoodinates) {
		this.originTerminalCoodinates = originTerminalCoodinates;
	}

	public String getDestinationTerminalCoordinates() {
		return destinationTerminalCoordinates;
	}

	public void setDestinationTerminalCoordinates(String destinationTerminalCoordinates) {
		this.destinationTerminalCoordinates = destinationTerminalCoordinates;
	}

	public String getServiceDeliveryCoordinates() {
		return serviceDeliveryCoordinates;
	}

	public void setServiceDeliveryCoordinates(String serviceDeliveryCoordinates) {
		this.serviceDeliveryCoordinates = serviceDeliveryCoordinates;
	}
	
}