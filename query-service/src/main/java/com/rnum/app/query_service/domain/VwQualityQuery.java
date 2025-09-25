package com.rnum.app.query_service.domain;

import java.util.Date;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.*;

@Entity
@Immutable
@Table(name = "vw_quality_query_dan03")
public class VwQualityQuery {

	@Id
	@Column(name = "telefono")
	private String idPhone;
	@Column(name = "fecha")
	private Date date;
	@Column(name = "reactivacion_candado")
	private String padlockReactivation;
	@Column(name = "estatus")
	private String status;

	public VwQualityQuery() {
	}

	public String getIdPhone() {
		return idPhone;
	}

	public Date getDate() {
		return date;
	}

	public String getPadlockReactivation() {
		return padlockReactivation;
	}

	public String getStatus() {
		return status;
	}

}