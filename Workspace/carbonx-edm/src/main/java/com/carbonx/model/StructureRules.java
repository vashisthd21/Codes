package com.carbonx.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "structure_rules")
public class StructureRules {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "rule_name")
	private String ruleName;

	@Column(name = "scope_category")
	private String scopeCategory;

	@Column(name = "rule_status")
	private String ruleStatus;

	@Column(name = "added_by")
	private String addedBy;

	@Column(name = "create_date")
	private long createOn = System.currentTimeMillis() / 1000;

	@Column(name = "modified_date")
	private long statusEditedOn = System.currentTimeMillis() / 1000;
}
