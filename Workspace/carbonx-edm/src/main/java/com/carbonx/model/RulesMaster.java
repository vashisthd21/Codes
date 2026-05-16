package com.carbonx.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "rules_master")
public class RulesMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "scope_id")
	private int scopeId;

	@Column(name = "entity_id")
	private int entityId;
	
	@Column(name = "client_id")
	private String clientId;
	
	@Column(name = "rule_name")
	private String ruleName;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;
}
