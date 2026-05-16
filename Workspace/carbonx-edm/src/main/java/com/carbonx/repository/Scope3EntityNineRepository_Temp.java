package com.carbonx.repository;

import com.carbonx.model.Scope3EntityNine;
import com.carbonx.model.Scope3EntityNine_Temp;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

public interface Scope3EntityNineRepository_Temp extends JpaRepository<Scope3EntityNine_Temp, Integer> {

    Page<Scope3EntityNine_Temp> findAllByCreateDateAfter(Pageable p, long createdDate);

//    @Query(value = "SELECT count(scope3_entity9.id) as formulaCount,scope3_entity9.method_name as formulaName FROM scope3_entity9 where scope3_entity9.create_date >=?1 group by scope3_entity9.method_name order by formulaCount desc", nativeQuery = true)
//    List<Map<String, Object>> getFormulaNameCount(long createdDate);
//
//    @Query(value = "SELECT * FROM scope3_entity9 WHERE id IN :ids AND create_date >= :createdDate ", nativeQuery = true)
//    Page<Scope3EntityNine_Temp> findAllByIdInAndCreateDateAfter(Pageable p, @Param("ids") List<Long> ids, long createdDate);
//
//    @Query(value = "SELECT * FROM scope3_entity9 WHERE bu_id = :buId AND source_zipcode = :src_zipcode AND destination_zipcode = :dst_zipcode AND source_address = :src_address AND destination_address = :dst_address AND source_country = :src_country AND destination_country = :dst_country AND reference_id = :refID AND data_date = :dataDate", nativeQuery = true)
//    Scope3EntityNine_Temp getExistingRecord(@Param("buId") String buId, @Param("src_zipcode") String src_zipcode, @Param("dst_zipcode") String dst_zipcode, @Param("src_address") String src_address, @Param("dst_address") String dst_address, @Param("src_country") String src_country, @Param("dst_country") String dst_country, @Param("refID") String refID, @Param("dataDate") String dataDate);
//    //(bu_id, source_zipcode, destination_zipcode, source_address, destination_address, source_country, destination_country, reference_id, data_date)

//    @Query(value = "SELECT COALESCE(MAX(row_number),0) + 1 from scope3_entity9_temp",nativeQuery = true)
//    long getMaxRowNumber();

    @Modifying
    @Transactional
    @Query(
            value = "Delete from scope3_entity9_temp where month_selected = :month_selected and year_selected = :year_selected and sub_activity ilike ANY (ARRAY(SELECT :modes));",
            nativeQuery = true
    )
    void deleteTable_Scope3entity9_temp(@Param("month_selected")int month_selected, @Param("year_selected")int year_selected, @Param("modes")List<String > modes);

    List<Scope3EntityNine_Temp> findByMilkrunId(int milkrunId);

    @Query(value = "Select distinct milkrun_id from scope3_entity9_temp where COALESCE(milkrun_id,0) != 0 and month_selected = :month_selected and year_selected = :year_selected and sub_activity in (:modes);", nativeQuery = true)
    List<Integer> findMaxMilkrunId(@Param("month_selected")int month_selected, @Param("year_selected")int year_selected, @Param("modes")List<String > modes);


}
