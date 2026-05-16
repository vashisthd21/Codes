package com.carbonx.repository;

import com.carbonx.model.AirportGeocodeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AirportGeocodeDataRepository extends JpaRepository<AirportGeocodeData, Long> {
    @Query("SELECT a FROM AirportGeocodeData a WHERE a.iataCode IN (:startPort, :endPort)")
    List<AirportGeocodeData> getGeocodes(@Param("startPort") String startPort, @Param("endPort") String endPort);
}
