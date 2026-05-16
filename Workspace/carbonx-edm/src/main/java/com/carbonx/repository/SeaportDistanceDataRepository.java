package com.carbonx.repository;

import com.carbonx.model.SeaportDistanceData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SeaportDistanceDataRepository extends JpaRepository<SeaportDistanceData, Long> {
    @Query("SELECT s FROM SeaportDistanceData s WHERE s.startPortCode = :startPortCode AND s.endPortCode = :endPortCode")
    Optional<SeaportDistanceData> findByStartPortCodeAndEndPortCode(@Param("startPortCode") String startPortCode, @Param("endPortCode") String endPortCode);

}
