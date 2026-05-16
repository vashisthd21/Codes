package com.carbonx.repository;

import com.carbonx.model.L1L3DistanceMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface L1L3DistanceMasterRepository extends JpaRepository<L1L3DistanceMaster, Long> {
    @Query("SELECT d FROM L1L3DistanceMaster d WHERE d.origin_latitude = :originLatitude " +
            "AND d.origin_longitude = :originLongitude " +
            "AND d.portLatitude = :portLatitude " +
            "AND d.portLongitude = :portLongitude")
    Optional<L1L3DistanceMaster> findByCoordinates(@Param("originLatitude") double originLatitude,
                                                   @Param("originLongitude") double originLongitude,
                                                   @Param("portLatitude") double portLatitude,
                                                   @Param("portLongitude") double portLongitude);
}
