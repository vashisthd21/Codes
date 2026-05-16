package com.carbonx.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
@Table(name = "loghub_distance_data", schema = "public")
public class LogHubDistanceData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double dist;

    private String durationUnit;

    private Double parsedSenderLatitude;

    private String recipientCity;

    private String recipientState;

    private String senderState;

    private String senderCountry;

    private String senderPostalCode;

    private String senderStreet;

    private String recipientStreet;

    private String recipientCountry;

    private String distanceUnit;

    private Double parsedSenderLongitude;

    private Double parsedRecipientLatitude;

    private Double parsedRecipientLongitude;

    private String senderCity;

    private String senderStatus;

    private String recipientPostalCode;

    private Double beeline;

    private Double time;

    private String recipientStatus;
}
