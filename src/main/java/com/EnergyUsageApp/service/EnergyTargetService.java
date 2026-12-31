package com.EnergyUsageApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.EnergyUsageApp.domain.EnergyTarget;
import com.EnergyUsageApp.dto.EnergyTargetDTO;
import com.EnergyUsageApp.dto.EnergyTargetSearchDTO;
import com.EnergyUsageApp.dto.EnergyTargetPageDTO;
import com.EnergyUsageApp.dto.EnergyTargetConvertCriteriaDTO;
import com.EnergyUsageApp.service.GenericService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface EnergyTargetService extends GenericService<EnergyTarget, Integer> {

	List<EnergyTarget> findAll();

	ResultDTO addEnergyTarget(EnergyTargetDTO energyTargetDTO, RequestDTO requestDTO);

	ResultDTO updateEnergyTarget(EnergyTargetDTO energyTargetDTO, RequestDTO requestDTO);

    Page<EnergyTarget> getAllEnergyTargets(Pageable pageable);

    Page<EnergyTarget> getAllEnergyTargets(Specification<EnergyTarget> spec, Pageable pageable);

	ResponseEntity<EnergyTargetPageDTO> getEnergyTargets(EnergyTargetSearchDTO energyTargetSearchDTO);
	
	List<EnergyTargetDTO> convertEnergyTargetsToEnergyTargetDTOs(List<EnergyTarget> energyTargets, EnergyTargetConvertCriteriaDTO convertCriteria);

	EnergyTargetDTO getEnergyTargetDTOById(Integer energyTargetId);



	
}
