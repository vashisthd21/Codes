package com.carbonx.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name = "loghub_geo_code_data", schema = "public")
public class LogHubGeoCodeData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "parsed_postal_code")
    private String parsedPostalCode;

    @Column(name = "parsed_street")
    private String parsedStreet;

    @Column(name = "parsed_latitude")
    private Double parsedLatitude;

    @Column(name = "city")
    private String city;

    @Column(name = "parsed_city")
    private String parsedCity;

    @Column(name = "country")
    private String country;

    @Column(name = "parsed_country")
    private String parsedCountry;

    @Column(name = "parsed_state")
    private String parsedState;

    @Column(name = "state")
    private String state;

    @Column(name = "street")
    private String street;

    @Column(name = "parsed_longitude")
    private Double parsedLongitude;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "validation_quality")
    private Double validationQuality;

    @Column(name = "created_at")
    private Long createdAt = System.currentTimeMillis() / 1000;
}
