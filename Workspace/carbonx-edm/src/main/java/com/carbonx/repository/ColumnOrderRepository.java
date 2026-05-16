package com.carbonx.repository;

import com.carbonx.model.ColumnOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ColumnOrderRepository extends JpaRepository<ColumnOrder, Integer> {

    @Modifying
    @Query("DELETE FROM ColumnOrder WHERE userId = :userId")
    void deleteByUserId(String userId);

    List<ColumnOrder> findByUserIdAndScopeAndEntityOrderByColumnOrder(String userId, int scopeId, int entityId);
}
