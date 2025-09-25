package com.rnum.app.query_service.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.rnum.app.query_service.domain.VwQualityQuery;

public interface IVwQualityQueryDao extends CrudRepository<VwQualityQuery, String>{

	@Query("SELECT q FROM VwQualityQuery AS q WHERE q.idPhone IN :ids")
	public List<VwQualityQuery> vwQualityQuery(@Param("ids") List<String> ids);

	@Query(value = "SELECT * FROM vw_quality_query_dan03 AS d03 WHERE d03.telefono IN (:idPhones) ORDER BY d03.estatus DESC, d03.telefono ASC", nativeQuery = true)
	public List<VwQualityQuery> vwQualityQuery03(@Param("idPhones") List<String> idPhones);

	@Query(value = "SELECT * FROM vw_quality_query_dan04 AS d04 WHERE d04.telefono IN (:idPhones) ORDER BY d04.estatus DESC, d04.telefono ASC", nativeQuery = true)
	public List<VwQualityQuery> vwQualityQuery04(@Param("idPhones") List<String> idPhones);
}