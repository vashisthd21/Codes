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
@Table(name = "client_priority", schema = "public")
public class ClientPriorityCofig {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "method_name")
	private String methodName;

	@Column(name = "scope_name")
	private String scopeName;

	@Column(name = "scope_id")
	private int scopeId;

	@Column(name = "entity_id")
	private int entityId;

	@Column(name = "method_priority")
	private int methodPriority;

	@Column(name = "client_id", nullable = false)
	private String clientId;
}
