package com.EnergyUsageApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.EnergyUsageApp.domain.EnergyReading;
import com.EnergyUsageApp.dto.EnergyReadingDTO;
import com.EnergyUsageApp.dto.EnergyReadingSearchDTO;
import com.EnergyUsageApp.dto.EnergyReadingPageDTO;
import com.EnergyUsageApp.dto.EnergyReadingConvertCriteriaDTO;
import com.EnergyUsageApp.service.GenericService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EnergyReadingService extends GenericService<EnergyReading, Integer> {

	List<EnergyReading> findAll();

	ResultDTO addEnergyReading(EnergyReadingDTO energyReadingDTO, RequestDTO requestDTO);

	ResultDTO updateEnergyReading(EnergyReadingDTO energyReadingDTO, RequestDTO requestDTO);

    Page<EnergyReading> getAllEnergyReadings(Pageable pageable);

    Page<EnergyReading> getAllEnergyReadings(Specification<EnergyReading> spec, Pageable pageable);

	ResponseEntity<EnergyReadingPageDTO> getEnergyReadings(EnergyReadingSearchDTO energyReadingSearchDTO);
	
	List<EnergyReadingDTO> convertEnergyReadingsToEnergyReadingDTOs(List<EnergyReading> energyReadings, EnergyReadingConvertCriteriaDTO convertCriteria);

	EnergyReadingDTO getEnergyReadingDTOById(Integer energyReadingId);



	
}
