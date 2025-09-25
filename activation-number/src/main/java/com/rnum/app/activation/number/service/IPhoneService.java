package com.rnum.app.activation.number.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.rnum.app.activation.number.domain.Phone;

public interface IPhoneService {
	
	public Iterable<Phone> iFindAll();
	
	public Page<Phone> iFindAllPage(Pageable pageable);
	
	public Optional<Phone> iFindById(String id);
	
	public Phone iSave(Phone phone);
	
	public void iDeleteById(String id);
	
	public List<Phone> importPhonesFromExcel(InputStream inputStream, String attendedMail) throws IOException;
}