package com.carbonx.repository;

import com.carbonx.model.Scope3EntityNine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;

public interface Scope3EntityNineRepository extends JpaRepository<Scope3EntityNine, Integer> {

    Page<Scope3EntityNine> findAllByCreateDateAfter(Pageable p, long createdDate);

    Page<Scope3EntityNine> findAllByIdAfter(Pageable p, int id);

    @Query(value = "SELECT count(scope3_entity9.id) as formulaCount,scope3_entity9.method_name as formulaName FROM scope3_entity9 where scope3_entity9.create_date >=?1 group by scope3_entity9.method_name order by formulaCount desc", nativeQuery = true)
    List<Map<String, Object>> getFormulaNameCount(long createdDate);

    @Query(value = "SELECT * FROM scope3_entity9 WHERE id IN :ids AND create_date >= :createdDate ", nativeQuery = true)
    Page<Scope3EntityNine> findAllByIdInAndCreateDateAfter(Pageable p, @Param("ids") List<Long> ids, long createdDate);

    @Modifying
    @Transactional
    @Query(value = " CALL store_scope3entity9_data(:month_chosen, :year_chosen, ARRAY[:modes]);", nativeQuery = true)
    void callSP_store_scope3entity9_data(@Param("month_chosen")int month_selected, @Param("year_chosen")int year_selected, @Param("modes")List<String> modes);

    @Modifying
    @Transactional
    @Query(value = "CALL get_milkrun_mapping(:month_chosen, :year_chosen, ARRAY[:modes])", nativeQuery = true)
    void call_get_milkrun_mapping(@Param("month_chosen")int month_selected, @Param("year_chosen")int year_selected, @Param("modes")List<String> modes);
}
