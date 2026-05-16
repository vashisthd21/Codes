package com.carbonx.repository;

import com.carbonx.model.LogHubDistanceData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface LogHubDistanceDataRepository extends JpaRepository<LogHubDistanceData, Long> {

	@Query("SELECT d FROM LogHubDistanceData d WHERE lower(d.senderCountry) LIKE lower(:senderCountry) AND " +
			"lower(d.senderCity) LIKE lower(:senderCity) AND " +
			"lower(d.senderPostalCode) LIKE lower(:senderPostalCode) AND " +
			"lower(d.recipientCountry) LIKE lower(:recipientCountry) AND " +
			"lower(d.recipientCity) LIKE lower(:recipientCity) AND " +
			"lower(d.recipientPostalCode) LIKE lower(:recipientPostalCode)")
    Optional<LogHubDistanceData> findDistance(String senderCountry, String senderCity, String senderPostalCode,
                                              String recipientCountry, String recipientCity, String recipientPostalCode);

	@Query("SELECT d FROM LogHubDistanceData d WHERE parsedSenderLatitude = :parsedSenderLatitude AND " +
			"parsedSenderLongitude = :parsedSenderLongitude AND " +
			"parsedRecipientLatitude = :parsedRecipientLatitude AND " +
			"parsedRecipientLongitude = :parsedRecipientLongitude")
	Optional<LogHubDistanceData> getDistanceUsingGeocodes(double parsedSenderLatitude, double parsedSenderLongitude,
														  double parsedRecipientLatitude, double parsedRecipientLongitude);
}