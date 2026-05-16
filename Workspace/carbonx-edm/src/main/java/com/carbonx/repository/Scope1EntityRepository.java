package com.carbonx.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.carbonx.model.Scope1Entity;

public interface Scope1EntityRepository extends JpaRepository<Scope1Entity, Integer> {

	public Page<Scope1Entity> findAllByCreateDateAfter(Pageable p, long createdDate);

	@Query(value = "SELECT count(scope1_entity.id) as formulaCount,scope1_entity.method_name as formulaName FROM scope1_entity where scope1_entity.create_date >=?1 group by scope1_entity.method_name order by formulaCount desc\n", nativeQuery = true)
	public List<Map<String, Object>> getFormulaNameCount(long createdDate);
	
	@Query(value = "SELECT count(scope1_entity.id) as formulaCount,scope1_entity.method_name as formulaName FROM scope1_entity where scope1_entity.create_date >=?2 and scope1_entity.entity=?1 group by scope1_entity.method_name order by formulaCount desc\n", nativeQuery = true)
	public List<Map<String, Object>> getFormulaNameCount(long entityId, long createdDate2);

//	@Query(value = "select * from scope1_entity where  id in  :ids and create_date >= :createdDate ", nativeQuery = true)
//	public Page<Scope1Entity> findAllByIdInAndCreateDateAfter(Pageable p, @Param("ids") List<Long> ids,
//			long createdDate);

	public Page<Scope1Entity> findAllByEntityAndCreateDateAfter(Integer entityId, Pageable p, long createdDate);

	@Query(value = "select * from scope1_entity where entity = :entityId and id in :listOfIds and create_date >= :createdDate", nativeQuery = true)
	public Page<Scope1Entity> findAllByEntityAndIdInAndCreateDateAfter(Integer entityId, Pageable p,
			List<Long> listOfIds, long createdDate);

}
