package com.carbonx.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name = "airport_geocode_data", schema = "public")
public class AirportGeocodeData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "iata_code")
    private String iataCode;

    @Column(name = "name")
    private String name;

    @Column(name = "city")
    private String city;

    @Column(name = "country")
    private String country;

    @Column(name = "icao_code")
    private String icaoCode;

    @Column(name = "latitude")
    private double latitude;

    @Column(name = "longitude")
    private double longitude;

    @Column(name = "create_date", updatable = false)
    private long createDate = System.currentTimeMillis() / 1000;
}
