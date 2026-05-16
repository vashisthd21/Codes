package com.carbonx.service.impl;

import com.carbonx.constants.Constants;
import com.carbonx.model.ApiResponse.EDMData;
import com.carbonx.model.*;
import com.carbonx.repository.*;
import com.carbonx.utils.CarbonXUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.*;

public class CheckComputationFormulas {

    public String checkFormulasOfScope1Entity(Scope1Entity scope1entity) {
        if (scope1entity.getEntity() == 1) {
            if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getTotalWeight()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getWeightUnit()))
                    && StringUtils.isNotBlank(scope1entity.getSupplierSpecificEF())) {
                return Constants.SupplierSpecificMethod;
            } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getTotalGoodServiceCost()))) {
                return Constants.SpendBasedMethod;
            } else if ((StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelName()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelQuantityUnit())))
                    || (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyConsumedQuantity()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyEmissionFactor())))
                    || (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyEmissionFactor()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getQuantityOfRefrigerantLeakage()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasLeakageName()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasLeakageType()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasEmissionIncludes())))) {
                return Constants.FuelBasedMethod;
            }
        } else if (scope1entity.getEntity() == 2) {
            if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getTotalWeight()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getWeightUnit()))
                    && StringUtils.isNotBlank(scope1entity.getSupplierSpecificEF())) {
                return Constants.SupplierSpecificMethod;
            } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getTotalGoodServiceCost()))) {
                return Constants.SpendBasedMethod;
            }
        } else if (scope1entity.getEntity() == 3) {
            if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getTotalWeight()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getWeightUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getDistance()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getDistanceUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getVehicleID()))) {
                return Constants.DistanceBasedMethod;
            } else if ((StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelName()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getFuelQuantityUnit())))
                    || (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyConsumedQuantity()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyEmissionFactor())))
                    || (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope1entity.getEnergyEmissionFactor()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getQuantityOfRefrigerantLeakage()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasLeakageName()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasLeakageType()))
                    && StringUtils.isNotBlank(
                    CarbonXUtils.convertToString(scope1entity.getRefrigerantGasEmissionIncludes())))) {
                return Constants.FuelBasedMethod;
            }
        }
        return Constants.IfNotMatchAny;
    }

    public String checkFormulasOfScope2Entity(Scope2Entity scope2Entity) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope2Entity.getEnergyType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope2Entity.getEnergyProviderName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope2Entity.getEnergyProviderLocation()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope2Entity.getEnergyConsumedQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope2Entity.getEnergyConsumedQuantityUnit()))) {
            return Constants.ComputationalMethods;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityOne(Scope3EntityOne scope3EntityOne) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getWeightPerUnit()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getTotalWeight()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getSupplierSpecificEF()))) {
            return Constants.SupplierSpecificMethod;
        } else if (StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getScope1And2EmissionBySupplier()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityOne.getMaterialInputsEmissionByTier1Supplier()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getMassOfWasteFromTier1Supplier()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getEfMaterialInput()))
                && StringUtils.isNotBlank(CarbonXUtils
                .convertToString(scope3EntityOne.getEissionsTransportOfMaterialInputsToTier1Supplier()))
                && StringUtils.isNotBlank(CarbonXUtils
                .convertToString(scope3EntityOne.getDistanceTransportOfMaterialInputsToTier1Supplier()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getWasteEmissionFromTier1Supplier()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getEf_VehicleType()))) {
            return Constants.HybridMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getTotalWeight()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getWeightPerUnit()))) {
            return Constants.AverageDataMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityOne.getTotalGoodsServicesCost()))) {
            return Constants.SpendBasedMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityTwo(Scope3EntityTwo scope3EntityTwo) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getTotalWeight()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getUnitAmountOfGoods()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getSupplierSpecificEF()))) {
            return Constants.SupplierSpecificMethod;
        } else if (StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getE1Scope1andScope2EmissionsBySupplier()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getUpstreamCapitalGoodsEmission()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getAmountOfEnergyUsed()))
                && StringUtils.isNotBlank(CarbonXUtils
                .convertToString(scope3EntityTwo.getDistanceCoveredFromRawMaterialOriginToSupplier()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getAmountOfWasteGenerated()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getScope12SpecificEmissionfactor()))) {
            return Constants.HybridMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getQtyofCapitalGoods()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getUnitAmountOfGoods()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getEmissionFactor()))) {
            return Constants.AverageDataMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getAmountofCapitalGoods()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getEmissionFactor()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwo.getTotalCost()))) {
            return Constants.SpendBasedMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityThree(Scope3EntityThree scope3EntityThree) {
        if ((StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityThree.getEmissionsFromFuelAndEnergyRelatedActivities())))
                || StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityThree.getUpstreamEmissionsOfPurchasedFuels()))
                || StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityThree.getUpstreamEmissionsOfPurchasedElectricity()))
                || StringUtils.isNotBlank(CarbonXUtils
                .convertToString(scope3EntityThree.getEmissionsFromTransmissionAndDistributionLosses()))
                || StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityThree
                .getEmissionsRelatedToTheGenerationOfPurchasedElectricityThatIsSoldToEndUsers()))) {
            return Constants.SupplierSpecificMethod;
        }
//		else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityThree.getTotalQtyOfFuel()))
//				&& StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityThree.getTAndDLossPercent()))) {
//			return Constants.AverageDataMethod;
//		} 
        else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityFour(Scope3EntityFour scope3EntityFour) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getFuelType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getFuelName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getFuelQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getEnergyConsumedQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getEnergyEmissionFactor()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getQuantityOfRefrigerantLeakage()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getRefrigerantGasLeakageName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getRefrigerantGasLeakageType()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityFour.getRefrigerantLeakageEmissionIncludes()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getFuelQuantityUnit()))) {
            return Constants.FuelBasedMethod;
        } else if (
            // StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getGoodsQuantity()))
            // &&
                StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getDistance()))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getDistanceUnit()))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(String.valueOf(scope3EntityFour.getVehicleID())))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getTotalWeight()))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getWeightUnit()))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getLoadType()))) {
            return Constants.DistanceBasedMethod;
        } else if (
//				StringUtils
//				.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getTransportationAndDistributionType()))
                StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getTransportationCost()))
                        && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getTransportationCostUnit()))
//				&& StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFour.getTotalEmission()))
        ) {
            return Constants.SpendBasedMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityFive(Scope3EntityFive scope3EntityFive) {
        if (StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityFive.getScope1and2EmissionByWasteTreatmentCompany()))) {
            return Constants.SupplierSpecificMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getMassOfWaste()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getWasteType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getTreatmentMethod()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getWasteName()))) {
            return Constants.WasteTypeSpecific;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getMassOfWaste()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getTreatmentMethod()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getPercentOfMassTreatment()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFive.getWasteType()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;

        }
    }

    public String checkFormulasOfScope3EntitySix(Scope3EntitySix scope3EntitySix) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getFuelType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getFuelName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getFuelQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getFuelQuantityUnit()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getEnergyConsumedQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getEnergyEmissionFactor()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getQuantityOfRefrigerantLeakage()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getRefrigerantGasLeakageName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getRefrigerantGasLeakageType()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntitySix.getRefrigerantLeakageEmissionIncludes()))) {
            return Constants.FuelBasedMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getDistance()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getDistanceUnit()))) {
            return Constants.DistanceBasedMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getTravelCost()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySix.getTravelCostUnit()))) {
            return Constants.SpendBasedMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntitySeven(Scope3EntitySeven scope3EntitySeven) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getDistance()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getTotalEmissions()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getCountOfEmployees()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getWorkingDaysPerYear()))) {
            return Constants.DistanceBasedMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getFuelType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getFuelName()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getFuelQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getFuelQuantityUnit()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getEnergyConsumedQuantity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getEnergyEmissionFactor()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getQuantityOfRefrigerantLeakage()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getRefrigerantGasLeakageName()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getRefrigerantGasLeakageType()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntitySeven.getRefrigerantLeakageEmissionIncludes()))) {
            return Constants.FuelBasedMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getCountOfEmployees()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getDistance()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getTotalEmissions()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntitySeven.getWorkingDaysPerYear()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityEight(Scope3EntityEight scope3EntityEight) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEmissionFactor()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getFuelSpend()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfEnergy()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getQtyOfRefrigerant()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfRefrigerant()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getQty()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfElectricity()))) {
            return Constants.AssetSpecificMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getFuelSpend()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEmissionFactor()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getQtyOfRefrigerant()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfRefrigerant()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getUpstreamLeasedAssetsEmission()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfFuel()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getQty()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEFOfElectricity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getTotalAreaOfLessor()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getAreaOfLessorUsedByLessi()))) {
            return Constants.LessorSpecificMethod;
        } else if (StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEmissionsAssetTypeBuildingSpaceBased()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getFloorSpaceOfBuildingType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getAsset())) && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEight.getEmissionsAssetTypeBased()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityNine(Scope3EntityNine scope3EntityNine) {

        String CalculatedMethod = null;

        if ("Air or Ocean".contains(scope3EntityNine.getSubActivity())) {
            if (StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getTransportationAndDistributionType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantityUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2Distance()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2DistanceUnit()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2VehicleId()))) {
                CalculatedMethod = Constants.DistanceBasedMethod;
            } else {
                CalculatedMethod = Constants.DistanceBasedMethod;
            }
        } else if ("Road".contains(scope3EntityNine.getSubActivity())) {
            if (StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getTransportationAndDistributionType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantityUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3Distance()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3DistanceUnit()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3VehicleId()))) {
                CalculatedMethod = Constants.DistanceBasedMethod;
            } else {
                CalculatedMethod = Constants.DistanceBasedMethod;
            }
        }
        return CalculatedMethod;
    }

    public String checkFormulasOfScope3EntityNine(Scope3EntityNine_Temp scope3EntityNine) {

        String CalculatedMethod = null;

        if ("Air or Ocean".contains(scope3EntityNine.getSubActivity())) {
            if (StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getTransportationAndDistributionType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantityUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2Distance()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2DistanceUnit()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getSourceNode2VehicleId()))) {
                CalculatedMethod = Constants.DistanceBasedMethod;
            } else {
                CalculatedMethod = Constants.DistanceBasedMethod;
            }
        } else if ("Road".contains(scope3EntityNine.getSubActivity())) {
            if (StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getTransportationAndDistributionType()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantity()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getGoodsQuantityUnit()))
                    && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3Distance()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3DistanceUnit()))
                    && StringUtils
                    .isNotBlank(CarbonXUtils.convertToString(scope3EntityNine.getNode2Node3VehicleId()))) {
                CalculatedMethod = Constants.DistanceBasedMethod;
            } else {
                CalculatedMethod = Constants.DistanceBasedMethod;
            }
        }
        return CalculatedMethod;
    }
    public String checkFormulasOfScope3EntityTen(Scope3EntityTen scope3EntityTen) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getAmountOfFuelUsed()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getEmissionFactorForFuelSource()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getQuantityOfElectricityConsumed()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getEmissionFactorForElectricity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getAmountOfLeakage()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getAmountOfWasteGenerated()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTen.getEmissionFactorSpecificToWaste()))) {
            return Constants.SiteSpecificMethod;
        } else if (StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityTen.getDownstreamProcessingOfSoldProductsEmission()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfscope3EntityEleven(Scope3EntityEleven scope3EntityEleven) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEleven.getElectricityUsed()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEleven.getEmissionsDueToElectricity()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityEleven.getDownstreamUseOfSoldProductsEmission()))) {
            return Constants.DirectUsePhaseEmissions;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityEleven.getTotalNoOfUses()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityEleven.getDownstreamUseOfSoldProductsEmission()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityEleven.getEmissionsDueToElectricity()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityTwelve(Scope3EntityTwelve scope3EntityTwelve) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getWasteTreatmentCompany()))) {
            return Constants.SupplierSpecificMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getMassOfWaste()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getTreatmentMethod()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getWasteType()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getWasteName()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getPercentOfMassTreatment()))) {
            return Constants.WasteTypeSpecific;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getMassOfWaste()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getTreatmentMethod()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getPercentOfMassTreatment()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityTwelve.getTotalEmissions()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.WasteTypeSpecific;
        }
    }

    public String checkFormulasOfScope3EntityThirteen(Scope3EntityThirteen scope3EntityThirteen) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityThirteen.getTotalAreaOfLessor()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityThirteen.getAreaOfLessorUsedByLessi()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityThirteen.getEmissionFactor()))) {
            return Constants.DownstreamLeasedAssets;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityFourteen(Scope3EntityFourteen scope3EntityFourteen) {
        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFourteen.getEmissions()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityFourteen.getEmissionsDueToFranchiseSpecifcMethod()))) {
            return Constants.FranchiseSpecificMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFourteen.getFloorSpace()))
                && StringUtils
                .isNotBlank(CarbonXUtils.convertToString(scope3EntityFourteen.getEmissionsDueToFloorSpace()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFourteen.getQtyOfAsset()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }

    public String checkFormulasOfScope3EntityFifteen(Scope3EntityFifteen scope3EntityFifteen) {

        if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getScope1Emissions()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getScope2EmissionsOf()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getShareOfEquity()))) {
            return Constants.InvestmentSpecificMethod;
        } else if (StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getTotalRevenueOfInvestee()))
                && StringUtils.isNotBlank(
                CarbonXUtils.convertToString(scope3EntityFifteen.getInvesteeCompanysSectorOfOperation()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getShareOfEquity()))
                && StringUtils.isNotBlank(CarbonXUtils.convertToString(scope3EntityFifteen.getTotalEmissions()))) {
            return Constants.AverageDataMethod;
        } else {
            return Constants.IfNotMatchAny;
        }
    }
    /*-----------------------------------------------------------------------------------------------------------------------*/

    // Formula Decision Making Methods For Scope1
    public Page<Scope1Entity> getPriorityMethodsScope1(Pageable p, EDMData data, long createdDate, String clientId,
                                                       Integer scopeId, Integer entityId, Scope1EntityRepository scope1EntityRepository,
                                                       VehicleMasterRepository vehicleMasterRepository,
                                                       ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        List<Map<String, Object>> formulaNameCount = null;
        if (entityId != 0) {
            formulaNameCount = scope1EntityRepository.getFormulaNameCount(entityId, createdDate);
        } else {
            formulaNameCount = scope1EntityRepository.getFormulaNameCount(createdDate);
        }
        Page<Scope1Entity> scope1entity = null;
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (entityId != 0) {
            if (listOfIds.isEmpty()) {
                scope1entity = scope1EntityRepository.findAllByEntityAndCreateDateAfter(entityId, p, createdDate);
            } else {
                scope1entity = scope1EntityRepository.findAllByEntityAndIdInAndCreateDateAfter(entityId, p, listOfIds,
                        createdDate);
            }
        } else {
            scope1entity = scope1EntityRepository.findAllByCreateDateAfter(p, createdDate);
        }
        for (Scope1Entity list : scope1entity) {
            long id = list.getVehicleID();
            Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
            list.setVehicleMaster(master);
        }
        if ((scope1entity.getTotalElements()) > 0)
            data.setOverallMethod(methodName);
        return scope1entity;
    }

    // Formula Decision Making Methods For Scope2
    public Page<Scope2Entity> getPriorityMethodsScope2(Pageable p, EDMData data, long createdDate, String clientId,
                                                       Integer scopeId, Integer entityId, Scope2EntityRepository scope2EntityRepository,
                                                       VehicleMasterRepository vehicleMasterRepository,
                                                       ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        List<Map<String, Object>> formulaNameCount = scope2EntityRepository.getFormulaNameCount(createdDate);
        Page<Scope2Entity> scope2Entity = null;
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope2Entity = scope2EntityRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope2Entity = scope2EntityRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        if (scope2Entity.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope2Entity;
    }

    // Formula Decision Making Methods For S3-1
    public Page<Scope3EntityOne> getPriorityMethodsScope3EntityOne(Pageable p, EDMData data, long createdDate,
                                                                   String clientId, Integer scopeId, Integer entityId, Scope3EntityOneRepository scope3EntityOneRepository,
                                                                   VehicleMasterRepository vehicleMasterRepository,
                                                                   ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityOne> scope3EntityOne = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityOneRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityOne = scope3EntityOneRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityOne = scope3EntityOneRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
//		for (Scope3EntityOne list : scope3EntityOne) {
//			long id = list.getv();
//			Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
//			list.setVehicleMaster(master);
//		}
        if (scope3EntityOne.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityOne;
    }

    // Formula Decision Making Methods For S3-2
    public Page<Scope3EntityTwo> getPriorityMethodsScope3EntityTwo(Pageable p, EDMData data, long createdDate,
                                                                   String clientId, Integer scopeId, Integer entityId, Scope3EntityTwoRepository scope3EntityTwoRepository,
                                                                   VehicleMasterRepository vehicleMasterRepository,
                                                                   ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityTwo> scope3EntityTwo = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityTwoRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityTwo = scope3EntityTwoRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityTwo = scope3EntityTwoRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        for (Scope3EntityTwo list : scope3EntityTwo) {
            long id = list.getVehicleID();
            Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
            list.setVehicleMaster(master);
        }
        if (scope3EntityTwo.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityTwo;
    }

    // Formula Decision Making Methods For S3-3
    public Page<Scope3EntityThree> getPriorityMethodsScope3EntityThree(Pageable p, EDMData data, long createdDate,
                                                                       String clientId, Integer scopeId, Integer entityId, Scope3EntityThreeRepository scope3EntityThreeRepository,
                                                                       VehicleMasterRepository vehicleMasterRepository,
                                                                       ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityThree> scope3EntityThree = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityThreeRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityThree = scope3EntityThreeRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityThree = scope3EntityThreeRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        if (scope3EntityThree.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityThree;
    }

    // Formula Decision Making Methods For S3-4
    public Page<Scope3EntityFour> getPriorityMethodsScope3EntityFour(Pageable p, EDMData data, long createdDate,
                                                                     String clientId, Integer scopeId, Integer entityId, Scope3EntityFourRepository scope3EntityFourRepository,
                                                                     VehicleMasterRepository vehicleMasterRepository,
                                                                     ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityFour> scope3EntityFour = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityFourRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityFour = scope3EntityFourRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityFour = scope3EntityFourRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        for (Scope3EntityFour list : scope3EntityFour) {
            long id = list.getVehicleID();
            Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
            list.setVehicleMaster(master);
        }
        if (scope3EntityFour.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityFour;
    }

    // Formula Decision Making Methods For S3-5
    public Page<Scope3EntityFive> getPriorityMethodsScope3EntityFive(Pageable p, EDMData data, long createdDate,
                                                                     String clientId, Integer scopeId, Integer entityId, Scope3EntityFiveRepository scope3EntityFiveRepository,
                                                                     VehicleMasterRepository vehicleMasterRepository,
                                                                     ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {

        Page<Scope3EntityFive> scope3EntityFive = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityFiveRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityFive = scope3EntityFiveRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityFive = scope3EntityFiveRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        if (scope3EntityFive.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityFive;
    }

    // Formula Decision Making Methods For S3-6
    public Page<Scope3EntitySix> getPriorityMethodsScope3EntitySix(Pageable p, EDMData data, long createdDate,
                                                                   String clientId, Integer scopeId, Integer entityId, Scope3EntitySixRepository scope3EntitySixRepository,
                                                                   VehicleMasterRepository vehicleMasterRepository,
                                                                   ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {

        Page<Scope3EntitySix> scope3EntitySix = null;
        List<Map<String, Object>> formulaNameCount = scope3EntitySixRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntitySix = scope3EntitySixRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntitySix = scope3EntitySixRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        for (Scope3EntitySix list : scope3EntitySix) {
            long id = list.getVehicleID();
            Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
            list.setVehicleMaster(master);
        }
        if (scope3EntitySix.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntitySix;
    }

    // Formula Decision Making Methods For S3-7
    public Page<Scope3EntitySeven> getPriorityMethodsScope3EntitySeven(Pageable p, EDMData data, long createdDate,
                                                                       String clientId, Integer scopeId, Integer entityId, Scope3EntitySevenRepository scope3EntitySevenRepository,
                                                                       VehicleMasterRepository vehicleMasterRepository,
                                                                       ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {

        Page<Scope3EntitySeven> scope3EntitySeven = null;
        List<Map<String, Object>> formulaNameCount = scope3EntitySevenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntitySeven = scope3EntitySevenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntitySeven = scope3EntitySevenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        for (Scope3EntitySeven list : scope3EntitySeven) {
            long id = list.getVehicleID();
            Optional<VehicleMaster> master = vehicleMasterRepository.findById(id);
            list.setVehicleMaster(master);
        }
        if (scope3EntitySeven.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntitySeven;
    }

    // Formula Decision Making Methods For S3-8

    public Page<Scope3EntityEight> getPriorityMethodsScope3EntityEight(Pageable p, EDMData data, long createdDate,
                                                                       String clientId, Integer scopeId, Integer entityId, Scope3EntityEightRepository scope3EntityEightRepository,
                                                                       VehicleMasterRepository vehicleMasterRepository,
                                                                       ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityEight> scope3EntityEight = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityEightRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityEight = scope3EntityEightRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityEight = scope3EntityEightRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        if (scope3EntityEight.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityEight;
    }

    // Formula Decision Making Methods For S3-9
    public Page<Scope3EntityNine> getPriorityMethodsScope3EntityNine(Pageable p, EDMData data, long createdDate,
                                                                     String clientId, Integer scopeId, Integer entityId, Scope3EntityNineRepository scope3EntityNineRepository,
                                                                     VehicleMasterRepository vehicleMasterRepository,
                                                                     ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr,
                                                                     Integer idsAfter, Map<String, String> searchParam, EntityManager entityManager) {
        Page<Scope3EntityNine> scope3EntityNine = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityNineRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);

        if (listOfIds.isEmpty()) {
            scope3EntityNine = findScope3EntityNineUsingFilters(entityManager, searchParam, idsAfter, createdDate, p);
        } else {
            scope3EntityNine = scope3EntityNineRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        for (Scope3EntityNine list : scope3EntityNine) {
            Long sourceNode2VehicleId = list.getSourceNode2VehicleId();
            Long node2node3VehicleId = list.getNode2Node3VehicleId();
            Long node3DestinationVehicleId = list.getNode3DestinationVehicleId();
            if (sourceNode2VehicleId != null && sourceNode2VehicleId > 0L) {
                Optional<VehicleMaster> sourceNode2Vehicle = vehicleMasterRepository.findById(sourceNode2VehicleId);
                list.setSourceNode2Vehicle(sourceNode2Vehicle.orElse(null));
            }
            if (node2node3VehicleId != null && node2node3VehicleId > 0L) {
                Optional<VehicleMaster> node2node3Vehicle = vehicleMasterRepository.findById(node2node3VehicleId);
                list.setNode2Node3Vehicle(node2node3Vehicle.orElse(null));
            }
            if (node3DestinationVehicleId != null && node3DestinationVehicleId > 0L) {
                Optional<VehicleMaster> node3DestinationVehicle = vehicleMasterRepository
                        .findById(node3DestinationVehicleId);
                list.setNode3DestinationVehicle(node3DestinationVehicle.orElse(null));
            }

        }
        if (scope3EntityNine.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityNine;
    }

    // Formula Decision Making Methods For S3-10
    public Page<Scope3EntityTen> getPriorityMethodsScope3EntityTen(Pageable p, EDMData data, long createdDate,
                                                                   String clientId, Integer scopeId, Integer entityId, Scope3EntityTenRepository scope3EntityTenRepository,
                                                                   VehicleMasterRepository vehicleMasterRepository,
                                                                   ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityTen> scope3EntityTen = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityTenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityTen = scope3EntityTenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityTen = scope3EntityTenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds, createdDate);
        }
        if (scope3EntityTen.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityTen;
    }

    // Formula Decision Making Methods For S3-11
    public Page<Scope3EntityEleven> getPriorityMethodsScope3EntityEleven(Pageable p, EDMData data, long createdDate,
                                                                         String clientId, Integer scopeId, Integer entityId,
                                                                         Scope3EntityElevenRepository scope3EntityElevenRepository, VehicleMasterRepository vehicleMasterRepository,
                                                                         ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityEleven> scope3EntityEleven = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityElevenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityEleven = scope3EntityElevenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityEleven = scope3EntityElevenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds,
                    createdDate);
        }
        if (scope3EntityEleven.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityEleven;
    }

    // Formula Decision Making Methods For S3-12
    public Page<Scope3EntityTwelve> getPriorityMethodsScope3EntityTwelve(Pageable p, EDMData data, long createdDate,
                                                                         String clientId, Integer scopeId, Integer entityId,
                                                                         Scope3EntityTwelveRepository scope3EntityTwelveRepository, VehicleMasterRepository vehicleMasterRepository,
                                                                         ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityTwelve> scope3EntityTwelve = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityTwelveRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityTwelve = scope3EntityTwelveRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityTwelve = scope3EntityTwelveRepository.findAllByIdInAndCreateDateAfter(p, listOfIds,
                    createdDate);
        }
        if (scope3EntityTwelve.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityTwelve;
    }

    // Formula Decision Making Methods For S3-13
    public Page<Scope3EntityThirteen> getPriorityMethodsScope3EntityThirteen(Pageable p, EDMData data, long createdDate,
                                                                             String clientId, Integer scopeId, Integer entityId,
                                                                             Scope3EntityThirteenRepository scope3EntityThirteenRepository,
                                                                             VehicleMasterRepository vehicleMasterRepository,
                                                                             ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {
        Page<Scope3EntityThirteen> scope3EntityThirteen = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityThirteenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);

        if (listOfIds.isEmpty()) {
            scope3EntityThirteen = scope3EntityThirteenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityThirteen = scope3EntityThirteenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds,
                    createdDate);
        }
        if (scope3EntityThirteen.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityThirteen;
    }

    // Formula Decision Making Methods For S3-14
    public Page<Scope3EntityFourteen> getPriorityMethodsScope3EntityFourteen(Pageable p, EDMData data, long createdDate,
                                                                             String clientId, Integer scopeId, Integer entityId,
                                                                             Scope3EntityFourteenRepository scope3EntityFourteenRepository,
                                                                             VehicleMasterRepository vehicleMasterRepository,
                                                                             ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {

        Page<Scope3EntityFourteen> scope3EntityFourteen = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityFourteenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityFourteen = scope3EntityFourteenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityFourteen = scope3EntityFourteenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds,
                    createdDate);
        }
        if (scope3EntityFourteen.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityFourteen;
    }

    // Formula Decision Making Methods For S3-15
    public Page<Scope3EntityFifteen> getPriorityMethodsScope3EntityFifteen(Pageable p, EDMData data, long createdDate,
                                                                           String clientId, Integer scopeId, Integer entityId,
                                                                           Scope3EntityFifteenRepository scope3EntityFifteenRepository,
                                                                           VehicleMasterRepository vehicleMasterRepository,
                                                                           ClientPriorityCofigRepository clientPriorityCofigRepository, String[] entityIdArr) {

        Page<Scope3EntityFifteen> scope3EntityFifteen = null;
        List<Map<String, Object>> formulaNameCount = scope3EntityFifteenRepository.getFormulaNameCount(createdDate);
        String methodName = "";
        List<Long> listOfIds = getListIds(entityIdArr);
        methodName = getMethodName(createdDate, clientId, scopeId, entityId, clientPriorityCofigRepository, methodName,
                formulaNameCount);
        if (listOfIds.isEmpty()) {
            scope3EntityFifteen = scope3EntityFifteenRepository.findAllByCreateDateAfter(p, createdDate);
        } else {
            scope3EntityFifteen = scope3EntityFifteenRepository.findAllByIdInAndCreateDateAfter(p, listOfIds,
                    createdDate);
        }
        if (scope3EntityFifteen.getTotalElements() > 0)
            data.setOverallMethod(methodName);
        return scope3EntityFifteen;
    }

    // Method For Utility

    private List<Long> getListIds(String[] entityIdArr) {
        List<Long> listOfIds = new ArrayList<Long>();
        if (entityIdArr != null) {
            List<String> list1 = Arrays.asList(entityIdArr);
            for (String s : list1) {
                listOfIds.add(Long.valueOf(s));
            }
        }
        return listOfIds;
    }

    private String getMethodName(long createdDate, String clientId, Integer scopeId, Integer entityId,
                                 ClientPriorityCofigRepository clientPriorityCofigRepository, String methodName,
                                 List<Map<String, Object>> formulaNameCount) {
        int countInt1;
        int countInt2;
        Object isCheckmethodName = null;

        if (!formulaNameCount.isEmpty()) {
            isCheckmethodName = formulaNameCount.get(0).get("formulaName");
        }
        if (!formulaNameCount.isEmpty() && formulaNameCount.size() > 1 && isCheckmethodName != null) {
            String count1 = formulaNameCount.get(0).get("formulaCount").toString();
            String count2 = formulaNameCount.get(1).get("formulaCount").toString();
            countInt1 = Integer.parseInt(count1);
            countInt2 = Integer.parseInt(count2);

            if (countInt1 == countInt2) {
                ClientPriorityCofig clientConfigData = clientPriorityCofigRepository.OrderByMethodPriority(clientId,
                        scopeId, entityId, true);

                if (clientConfigData != null) {
                    methodName = clientConfigData.getMethodName();
                } else {
                    methodName = formulaNameCount.get(0).get("formulaName").toString();
                }

            } else if (isCheckmethodName != null) {
                methodName = formulaNameCount.get(0).get("formulaName").toString();
            }
        } else {
            if (isCheckmethodName != null) {
                methodName = formulaNameCount.get(0).get("formulaName").toString();
            }
        }
        return methodName;
    }

    public Page<Scope3EntityNine> findScope3EntityNineUsingFilters(EntityManager entityManager, String column1, String column2, String column3, String column4, String column5,
                                                                   String value1, String value2, String value3, String value4, String value5, Integer idsAfter, long createdDate, Pageable pageable){
        String jpql = "SELECT s3e9 FROM Scope3EntityNine s3e9 WHERE 1=1";
        TypedQuery<Scope3EntityNine> query;

        // Add conditions for each provided column and value pair
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(s3e9." + column1 + ") = lower(:value1))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(s3e9." + column2 + ") = lower(:value2))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(s3e9." + column3 + ") = lower(:value3))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(s3e9." + column4 + ") = lower(:value4))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(s3e9." + column5 + ") = lower(:value5))";
        }
        // Add condition for idsAfter
        if (idsAfter != null) {
            jpql += " AND s3e9.id > :idsAfter";
        }

        // Add condition for createdDate
        if (createdDate > 0) {
            jpql += " AND s3e9.createDate > :createdDate";
        }

        // Adding an ORDER BY clause based on the pageable's sort
        if (pageable.getSort() != null && pageable.getSort().isSorted()) {
            StringBuilder orderByClause = new StringBuilder(" ORDER BY ");

            // Iterate through the sorting criteria and add them to the ORDER BY clause
            for (Sort.Order order : pageable.getSort()) {
                orderByClause.append("s3e9.").append(order.getProperty()).append(" ").append(order.getDirection()).append(", ");
            }

            // Remove trailing comma and space
            orderByClause.setLength(orderByClause.length() - 2);

            // Append the ORDER BY clause to the JPQL query
            jpql += orderByClause.toString();
        }

        // Create the query with the constructed JPQL
        query = entityManager.createQuery(jpql, Scope3EntityNine.class);

        // Set parameter values for each column
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }
        if (idsAfter != null) {
            query.setParameter("idsAfter", idsAfter);
        }
        if (createdDate > 0) {
            query.setParameter("createdDate", createdDate);
        }

        // Paginate the results
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        // Execute the query and return the result
        List<Scope3EntityNine> resultList = query.getResultList();

        long total = (com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value1) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value2) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value3)
                && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value4) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value5)
                && (idsAfter == null || idsAfter == 0) && createdDate <= 0)
                ? countTotalResults(entityManager)
                : countTotalResults(entityManager, column1, column2, column3, column4, column5, value1, value2, value3, value4, value5, idsAfter, createdDate);

        return new PageImpl<>(resultList, pageable, total);
    }

    private long countTotalResults(EntityManager entityManager) {
        String countJpql = "SELECT COUNT(s3e9) FROM Scope3EntityNine s3e9";
        return entityManager.createQuery(countJpql, Long.class).getSingleResult();
    }

    private long countTotalResults(EntityManager entityManager, String column1, String column2, String column3, String column4, String column5,
                                   String value1, String value2, String value3, String value4, String value5, Integer idsAfter, long createdDate){
        String jpql = "SELECT COUNT(s3e9) FROM Scope3EntityNine s3e9 WHERE 1=1"; // Start the query with a dummy condition to ensure correct concatenation

        // Add conditions for each provided column and value pair
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(s3e9." + column1 + ") = lower(:value1))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(s3e9." + column2 + ") = lower(:value2))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(s3e9." + column3 + ") = lower(:value3))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(s3e9." + column4 + ") = lower(:value4))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(s3e9." + column5 + ") = lower(:value5))";
        }
        // Add condition for idsAfter
        if (idsAfter != null) {
            jpql += " AND s3e9.id > :idsAfter";
        }

        // Add condition for createdDate
        if (createdDate > 0) {
            jpql += " AND s3e9.createDate > :createdDate";
        }

        // Create the query with the constructed JPQL
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        // Set parameter values for each column
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }
        // Set parameters for idsAfter and createdDate
        if (idsAfter != null) {
            query.setParameter("idsAfter", idsAfter);
        }
        if (createdDate > 0) {
            query.setParameter("createdDate", createdDate);
        }

        // Execute the query and return the result
        return query.getSingleResult();
    }

    public Page<Scope3EntityNine> findScope3EntityNineUsingFilters(EntityManager entityManager, Map<String, String> searchParam,
            Integer idsAfter, long createdDate, Pageable pageable) {
        // Start building the JPQL query with a default condition
        String jpql = "SELECT s3e9 FROM Scope3EntityNine s3e9 WHERE 1=1";

        // Add conditions for each provided key-value pair
        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if ((key.equals("consignmentStartDate") || key.equals("consignmentReachDate") || key.equals("transactionDate") ||
                        key.equals("dataDate")) && value.equalsIgnoreCase("NA")) { // Safe check for date columns
                    jpql += " AND (s3e9." + key + " IS NULL)";
                } else if(value.equalsIgnoreCase("NA") || value.equalsIgnoreCase("N A"))
                    jpql += " AND (lower(s3e9." + key + ") IN ('','NA','N A','na','n a') or lower(s3e9." + key + ") IS NULL)";
                else if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") || key.equals("transactionDate") ||
                        key.equals("dataDate"))
                    jpql += " AND s3e9." + key + " = :value_" + key;
                else
                    jpql += " AND lower(s3e9." + key + ") = lower(:value_" + key + ")";
            }
        }

        // Additional conditions for idsAfter and createdDate
        if (idsAfter != null) {
            jpql += " AND s3e9.id > :idsAfter";
        }

        if (createdDate > 0) {
            jpql += " AND s3e9.createDate > :createdDate";
        }

        // Adding an ORDER BY clause based on the pageable's sort
        if (pageable.getSort() != null && pageable.getSort().isSorted()) {
            StringBuilder orderByClause = new StringBuilder(" ORDER BY ");

            // Iterate through the sorting criteria and add them to the ORDER BY clause
            for (Sort.Order order : pageable.getSort()) {
                orderByClause.append("s3e9.").append(order.getProperty()).append(" ").append(order.getDirection()).append(", ");
            }

            // Remove trailing comma and space
            orderByClause.setLength(orderByClause.length() - 2);

            // Append the ORDER BY clause to the JPQL query
            jpql += orderByClause.toString();
        }

        // Create the TypedQuery and set parameters based on the constructed JPQL
        TypedQuery<Scope3EntityNine> query = entityManager.createQuery(jpql, Scope3EntityNine.class);

        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") ||
                        key.equals("transactionDate") || key.equals("dataDate")) {
                    query.setParameter("value_" + key, java.sql.Date.valueOf(LocalDate.parse(value)));  // Parse to correct date type
                } else {
                    query.setParameter("value_" + key, value);  // Safe for non-date columns
                }
            }
        }

        if (idsAfter != null) {
            query.setParameter("idsAfter", idsAfter);
        }

        if (createdDate > 0) {
            query.setParameter("createdDate", createdDate);
        }

        // Apply pagination
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<Scope3EntityNine> resultList = query.getResultList();

        long total = countTotalResults(entityManager, searchParam, idsAfter, createdDate);

        return new PageImpl<>(resultList, pageable, total);
    }

    private long countTotalResults(EntityManager entityManager, Map<String, String> searchParam, Integer idsAfter, long createdDate) {
        String jpql = "SELECT COUNT(s3e9) FROM Scope3EntityNine s3e9 WHERE 1=1";

        // Add conditions for each provided key-value pair
        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if ((key.equals("consignmentStartDate") || key.equals("consignmentReachDate") || key.equals("transactionDate") ||
                        key.equals("dataDate")) && value.equalsIgnoreCase("NA")) { // Safe check for date columns
                    jpql += " AND (s3e9." + key + " IS NULL)";
                } else if(value.equalsIgnoreCase("NA") || value.equalsIgnoreCase("N A"))
                    jpql += " AND (lower(s3e9." + key + ") IN ('','NA','N A','na','n a') or lower(s3e9." + key + ") IS NULL)";
                else if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") || key.equals("transactionDate") ||
                        key.equals("dataDate"))
                    jpql += " AND s3e9." + key + " = :value_" + key;
                else
                    jpql += " AND lower(s3e9." + key + ") = lower(:value_" + key + ")";
            }
        }

        // Additional conditions for idsAfter and createdDate
        if (idsAfter != null) {
            jpql += " AND s3e9.id > :idsAfter";
        }

        if (createdDate > 0) {
            jpql += " AND s3e9.createDate > :createdDate";
        }

        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        // Set parameter values for each key-value pair
        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") ||
                        key.equals("transactionDate") || key.equals("dataDate")) {
                    query.setParameter("value_" + key, java.sql.Date.valueOf(LocalDate.parse(value)));  // Parse to correct date type
                } else {
                    query.setParameter("value_" + key, value);  // Safe for non-date columns
                }
            }
        }

        if (idsAfter != null) {
            query.setParameter("idsAfter", idsAfter);
        }

        if (createdDate > 0) {
            query.setParameter("createdDate", createdDate);
        }

        return query.getSingleResult();
    }


}
