package com.carbonx.repository;

import com.carbonx.model.RawDataRulesStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface RawDataRulesStatusRepository extends JpaRepository<RawDataRulesStatus, Integer> {

    @Query(value = "SELECT rm.rule_name, rm.total_count, r.description FROM rules_master r INNER JOIN (SELECT rm.rule_name, " +
            " SUM(rs.count) AS total_count FROM raw_data_rules_status rs, rules_master rm " +
            "WHERE rm.id = rs.rule_id AND rs.create_date >= :startDate AND rs.create_date <= :endDate GROUP BY rule_name) rm ON r.rule_name = rm.rule_name ORDER BY rm.rule_name ASC", nativeQuery = true)
    public List<Map<String, Object>> findAllUsingBoth(long startDate, long endDate);
}
