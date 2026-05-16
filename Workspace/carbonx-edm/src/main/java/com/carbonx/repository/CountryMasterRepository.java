package com.carbonx.repository;

import com.carbonx.model.CountryMaster;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryMasterRepository extends JpaRepository<CountryMaster,Integer> {

    public CountryMaster findByCountryCode(String countryCode);

}
