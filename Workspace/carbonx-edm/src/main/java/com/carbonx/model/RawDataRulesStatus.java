package com.carbonx.model;

import javax.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "raw_data_rules_status", uniqueConstraints = { @UniqueConstraint(columnNames = {"reference_id", "rule_id"})})
public class RawDataRulesStatus {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "reference_id")
	private String referenceId;
	
	@Column(name = "rule_id")
	private int ruleId;
	
	@Column(name = "count")
	private int count = 0;
	
	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;
}
