package com.carbonx.repository;

import com.carbonx.model.LogHubDistanceData;
import com.carbonx.model.LogHubGeoCodeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LogHubGeoCodeDataRepository extends JpaRepository<LogHubGeoCodeData, Long> {

	@Query("SELECT d FROM LogHubGeoCodeData d WHERE lower(d.country) LIKE lower(:country) AND " +
			"lower(d.city) LIKE lower(:city) AND " +
			"lower(d.postalCode) LIKE lower(:postalCode)")
    Optional<LogHubGeoCodeData> findGeoCode(String country, String city, String postalCode);

	@Query("SELECT d FROM LogHubGeoCodeData d WHERE lower(d.country) LIKE lower(:country) AND " +
			"lower(d.city) LIKE lower(:city) AND " +
			"lower(d.postalCode) LIKE lower(:postalCode) AND " +
			"lower(d.street) LIKE lower(:street)")
	Optional<LogHubGeoCodeData> findGeoCode(String country, String city, String postalCode, String street);
}