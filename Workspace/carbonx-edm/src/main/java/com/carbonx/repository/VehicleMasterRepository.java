package com.carbonx.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carbonx.model.VehicleMaster;

public interface VehicleMasterRepository extends JpaRepository<VehicleMaster, Long> {

	@Query("SELECT vm FROM com.carbonx.model.VehicleMaster vm WHERE " + "(:searchValue is null or :searchValue = '' OR"
			+ "    vm.transporterName LIKE '%' || :searchValue || '%' OR "
			+ "    vm.transporterId LIKE '%' || :searchValue || '%' OR "
			+ "    vm.vehicleNumber LIKE '%' || :searchValue || '%' OR "
			+ "    vm.routeName LIKE '%' || :searchValue || '%' OR "
			+ "    vm.routeId LIKE '%' || :searchValue || '%' OR "
			+ "             vm.buId LIKE '%' || :searchValue || '%' OR "
			+ "    vm.teamId LIKE '%' || :searchValue || '%' OR "
			+ "    vm.makeAndModel LIKE '%' || :searchValue || '%')")
	Page<VehicleMaster> findVehicleMaster(@Param("searchValue") String searchValue, Pageable p);

	List<VehicleMaster> findByModeOfTransport(String mode);

	List<VehicleMaster> findByModeOfTransportAndDefraVehicleType(String mode, String defraVehicleType);

//	@Query("SELECT vm FROM VehicleMaster vm WHERE (:column1 is null or :column1 = '' OR vm.column1 = :value1) ")
//	Page<VehicleMaster> findVehicleMasterUsingFilter(@Param("column1") String column1,
//													 @Param("value1") String value1,
//													 Pageable pageable);
}
