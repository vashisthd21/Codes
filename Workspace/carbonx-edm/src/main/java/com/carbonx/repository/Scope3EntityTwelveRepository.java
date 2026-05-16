package com.carbonx.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carbonx.model.Scope3EntityTwelve;

public interface Scope3EntityTwelveRepository extends JpaRepository<Scope3EntityTwelve, Integer> {

	public Page<Scope3EntityTwelve> findAllByCreateDateAfter(Pageable p, long createdDate);

	@Query(value = "SELECT count(scope3_entity12.id) as formulaCount,scope3_entity12.method_name as formulaName FROM scope3_entity12 where scope3_entity12.create_date >=?1 group by scope3_entity12.method_name order by formulaCount desc\n", nativeQuery = true)
	public List<Map<String, Object>> getFormulaNameCount(long createdDate);

	@Query(value = "select * from scope3_entity12 where  id in  :ids and create_date >= :createdDate ", nativeQuery = true)
	public Page<Scope3EntityTwelve> findAllByIdInAndCreateDateAfter(Pageable p,@Param("ids") List<Long> ids, long createdDate);

}
