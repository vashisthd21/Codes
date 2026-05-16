package com.carbonx.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carbonx.model.CurrencyMaster;

public interface CurrencyMasterRepository extends JpaRepository<CurrencyMaster, Integer> {

	public CurrencyMaster findByCountryCode(String string);

}
