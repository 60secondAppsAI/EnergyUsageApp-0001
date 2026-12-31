package com.EnergyUsageApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.EnergyUsageApp.domain.EnergyCost;
import com.EnergyUsageApp.dto.EnergyCostDTO;
import com.EnergyUsageApp.dto.EnergyCostSearchDTO;
import com.EnergyUsageApp.dto.EnergyCostPageDTO;
import com.EnergyUsageApp.dto.EnergyCostConvertCriteriaDTO;
import com.EnergyUsageApp.service.GenericService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EnergyCostService extends GenericService<EnergyCost, Integer> {

	List<EnergyCost> findAll();

	ResultDTO addEnergyCost(EnergyCostDTO energyCostDTO, RequestDTO requestDTO);

	ResultDTO updateEnergyCost(EnergyCostDTO energyCostDTO, RequestDTO requestDTO);

    Page<EnergyCost> getAllEnergyCosts(Pageable pageable);

    Page<EnergyCost> getAllEnergyCosts(Specification<EnergyCost> spec, Pageable pageable);

	ResponseEntity<EnergyCostPageDTO> getEnergyCosts(EnergyCostSearchDTO energyCostSearchDTO);
	
	List<EnergyCostDTO> convertEnergyCostsToEnergyCostDTOs(List<EnergyCost> energyCosts, EnergyCostConvertCriteriaDTO convertCriteria);

	EnergyCostDTO getEnergyCostDTOById(Integer energyCostId);



	
}
