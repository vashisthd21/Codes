package com.carbonx.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.carbonx.model.ClientPriorityCofig;

public interface ClientPriorityCofigRepository extends JpaRepository<ClientPriorityCofig, Integer> {

	@Query(value = "select * from client_priority"
			+ " where client_priority.client_id =?1  and client_priority.scope_id =?2"
			+ " and client_priority.entity_id =?3"
			+ " order by client_priority.method_priority desc limit 1", nativeQuery = true)
	public ClientPriorityCofig OrderByMethodPriority(String clientId, Integer scopeId, Integer entityId, Boolean isPriority);

	public boolean existsByClientId(String clientId);

}
