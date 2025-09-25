package com.rnum.app.query_service.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.data.repository.query.Param;

import com.rnum.app.query_service.domain.VwQualityQuery;

public interface IVwQualityQueryService {
	
	public Iterable<VwQualityQuery> iFindAll();

	public List<VwQualityQuery> vwQualityQuery(@Param("ids") List<String> ids);

	public List<VwQualityQuery> vwQualityQuery03(@Param("idPhones") List<String> idPhones);

	public List<VwQualityQuery> vwQualityQuery04(@Param("idPhones") List<String> idPhones);
	
	public List<VwQualityQuery> vwQualityQuery03Then04(List<String> idPhones);

	public List<String> importPhonesFromExcel(InputStream inputStream) throws IOException;
		
}