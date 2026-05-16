package com.carbonx.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name = "l1_l3_distance_data", schema = "public")
public class L1L3DistanceMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "port_code")
    private String portName;

    @Column(name = "port_latitude")
    private double portLatitude;

    @Column(name = "port_longitude")
    private double portLongitude;

    @Column(name = "distance")
    private double distance;

    @Column(name = "origin_country")
    private String originCountry;

    @Column(name = "origin_city")
    private String originCity;

    @Column(name = "origin_postal_code")
    private String originPostalCode;

    @Column(name = "origin_street")
    private String originStreet;

    @Column(name = "origin_latitude")
    private double origin_latitude;

    @Column(name = "origin_longitude")
    private double origin_longitude;

    @Column(name = "create_date", updatable = false)
    private long createDate = System.currentTimeMillis() / 1000;

}
