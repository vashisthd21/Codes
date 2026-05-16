package com.carbonx.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name = "seaport_distance_data", schema = "public")

public class SeaportDistanceData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_port_code")
    private String startPortCode;

    @Column(name = "start_port_latitude")
    private double startPortLatitude;

    @Column(name = "start_port_longitude")
    private double startPortLongitude;

    @Column(name = "end_port_code")
    private String endPortCode;

    @Column(name = "end_port_latitude")
    private double endPortLatitude;

    @Column(name = "end_port_longitude")
    private double endPortLongitude;

    @Column(name = "distance")
    private double distance;

    @Column(name = "create_date", updatable = false)
    private long createDate = System.currentTimeMillis() / 1000;
}
