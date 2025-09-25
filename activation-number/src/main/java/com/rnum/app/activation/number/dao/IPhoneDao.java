package com.rnum.app.activation.number.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.rnum.app.activation.number.domain.Phone;

public interface IPhoneDao extends CrudRepository<Phone, String>, PagingAndSortingRepository<Phone, String> {

}