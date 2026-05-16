package com.carbonx.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Data
@Table(name = "column_order", schema = "public")
public class ColumnOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    @JsonIgnore
    private int scope = 0;

    @Column
    @JsonIgnore
    private int entity = 0;

    @Column
    @JsonIgnore
    private String userId;

    @Column
    private String columnName;

    @Column
    private int columnOrder = 0;
}
