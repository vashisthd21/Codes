package com.carbonx.repository;

import com.carbonx.model.StructureSheetStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Map;
import java.util.Optional;

public interface StructureSheetStatusRepository extends JpaRepository<StructureSheetStatus, Integer> {

    @Query(value = "SELECT sum(total_available_row) as totalAvailableRow,sum(success_row) as successRow,sum(failed_row) as failedRow,sum(unique_row) as uniqueRow "
            + "FROM structure_sheet_status WHERE create_date >= :startDate AND create_date <= :endDate", nativeQuery = true)
    Map<String, Object> getCountBCreateDateBetween(long startDate, long endDate);

    Optional<StructureSheetStatus> findByReferenceId(String referenceId);

    Page<StructureSheetStatus> findByCreateDateBetween(long startTime, long endTime, Pageable pageable);

}
