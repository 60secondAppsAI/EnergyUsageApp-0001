package com.EnergyUsageApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.EnergyUsageApp.domain.EnergyMeter;
import com.EnergyUsageApp.dto.EnergyMeterDTO;
import com.EnergyUsageApp.dto.EnergyMeterSearchDTO;
import com.EnergyUsageApp.dto.EnergyMeterPageDTO;
import com.EnergyUsageApp.dto.EnergyMeterConvertCriteriaDTO;
import com.EnergyUsageApp.service.GenericService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EnergyMeterService extends GenericService<EnergyMeter, Integer> {

	List<EnergyMeter> findAll();

	ResultDTO addEnergyMeter(EnergyMeterDTO energyMeterDTO, RequestDTO requestDTO);

	ResultDTO updateEnergyMeter(EnergyMeterDTO energyMeterDTO, RequestDTO requestDTO);

    Page<EnergyMeter> getAllEnergyMeters(Pageable pageable);

    Page<EnergyMeter> getAllEnergyMeters(Specification<EnergyMeter> spec, Pageable pageable);

	ResponseEntity<EnergyMeterPageDTO> getEnergyMeters(EnergyMeterSearchDTO energyMeterSearchDTO);
	
	List<EnergyMeterDTO> convertEnergyMetersToEnergyMeterDTOs(List<EnergyMeter> energyMeters, EnergyMeterConvertCriteriaDTO convertCriteria);

	EnergyMeterDTO getEnergyMeterDTOById(Integer energyMeterId);



	
}
