package com.carbonx.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carbonx.model.Scope2Entity;

public interface Scope2EntityRepository extends JpaRepository<Scope2Entity, Integer> {

	public Page<Scope2Entity> findAllByCreateDateAfter(Pageable p, long createdDate);

	@Query(value = "SELECT count(scope2_entity.id) as formulaCount,scope2_entity.method_name as formulaName FROM scope2_entity where scope2_entity.create_date >=?1 group by scope2_entity.method_name order by formulaCount desc\n", nativeQuery = true)
	public List<Map<String, Object>> getFormulaNameCount(long createdDate);

	@Query(value = "select * from scope2_entity where  id in  :ids and create_date >= :createdDate ", nativeQuery = true)
	public Page<Scope2Entity> findAllByIdInAndCreateDateAfter(Pageable p,@Param("ids") List<Long> ids, long createdDate);

}
