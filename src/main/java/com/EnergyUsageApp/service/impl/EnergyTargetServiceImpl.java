package com.EnergyUsageApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.EnergyUsageApp.dao.GenericDAO;
import com.EnergyUsageApp.service.GenericService;
import com.EnergyUsageApp.service.impl.GenericServiceImpl;
import com.EnergyUsageApp.dao.EnergyTargetDAO;
import com.EnergyUsageApp.domain.EnergyTarget;
import com.EnergyUsageApp.dto.EnergyTargetDTO;
import com.EnergyUsageApp.dto.EnergyTargetSearchDTO;
import com.EnergyUsageApp.dto.EnergyTargetPageDTO;
import com.EnergyUsageApp.dto.EnergyTargetConvertCriteriaDTO;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import com.EnergyUsageApp.service.EnergyTargetService;
import com.EnergyUsageApp.util.ControllerUtils;


@Service
public class EnergyTargetServiceImpl extends GenericServiceImpl<EnergyTarget, Integer> implements EnergyTargetService {

    private final static Logger logger = LoggerFactory.getLogger(EnergyTargetServiceImpl.class);

	@Autowired
	EnergyTargetDAO energyTargetDao;

	

	@Override
	public GenericDAO<EnergyTarget, Integer> getDAO() {
		return (GenericDAO<EnergyTarget, Integer>) energyTargetDao;
	}
	
	public List<EnergyTarget> findAll () {
		List<EnergyTarget> energyTargets = energyTargetDao.findAll();
		
		return energyTargets;	
		
	}

	public ResultDTO addEnergyTarget(EnergyTargetDTO energyTargetDTO, RequestDTO requestDTO) {

		EnergyTarget energyTarget = new EnergyTarget();

		energyTarget.setEnergyTargetId(energyTargetDTO.getEnergyTargetId());

		energyTarget.setLocationCode(energyTargetDTO.getLocationCode());

		energyTarget.setPeriodStart(energyTargetDTO.getPeriodStart());

		energyTarget.setPeriodEnd(energyTargetDTO.getPeriodEnd());

		energyTarget.setTargetKwh(energyTargetDTO.getTargetKwh());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		energyTarget = energyTargetDao.save(energyTarget);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EnergyTarget> getAllEnergyTargets(Pageable pageable) {
		return energyTargetDao.findAll(pageable);
	}

	public Page<EnergyTarget> getAllEnergyTargets(Specification<EnergyTarget> spec, Pageable pageable) {
		return energyTargetDao.findAll(spec, pageable);
	}

	public ResponseEntity<EnergyTargetPageDTO> getEnergyTargets(EnergyTargetSearchDTO energyTargetSearchDTO) {
	
			Integer energyTargetId = energyTargetSearchDTO.getEnergyTargetId(); 
 			String locationCode = energyTargetSearchDTO.getLocationCode(); 
 			Date periodStart = energyTargetSearchDTO.getPeriodStart();
 			Date periodEnd = energyTargetSearchDTO.getPeriodEnd();
  			String sortBy = energyTargetSearchDTO.getSortBy();
			String sortOrder = energyTargetSearchDTO.getSortOrder();
			String searchQuery = energyTargetSearchDTO.getSearchQuery();
			Integer page = energyTargetSearchDTO.getPage();
			Integer size = energyTargetSearchDTO.getSize();

	        Specification<EnergyTarget> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, energyTargetId, "energyTargetId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, locationCode, "locationCode"); 
			
			spec = ControllerUtils.andIfNecessary(spec, periodStart, "periodStart");
			
			spec = ControllerUtils.andIfNecessary(spec, periodEnd, "periodEnd");
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("locationCode")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<EnergyTarget> energyTargets = this.getAllEnergyTargets(spec, pageable);
		
		//System.out.println(String.valueOf(energyTargets.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(energyTargets.getTotalPages()));
		
		List<EnergyTarget> energyTargetsList = energyTargets.getContent();
		
		EnergyTargetConvertCriteriaDTO convertCriteria = new EnergyTargetConvertCriteriaDTO();
		List<EnergyTargetDTO> energyTargetDTOs = this.convertEnergyTargetsToEnergyTargetDTOs(energyTargetsList,convertCriteria);
		
		EnergyTargetPageDTO energyTargetPageDTO = new EnergyTargetPageDTO();
		energyTargetPageDTO.setEnergyTargets(energyTargetDTOs);
		energyTargetPageDTO.setTotalElements(energyTargets.getTotalElements());
		return ResponseEntity.ok(energyTargetPageDTO);
	}

	public List<EnergyTargetDTO> convertEnergyTargetsToEnergyTargetDTOs(List<EnergyTarget> energyTargets, EnergyTargetConvertCriteriaDTO convertCriteria) {
		
		List<EnergyTargetDTO> energyTargetDTOs = new ArrayList<EnergyTargetDTO>();
		
		for (EnergyTarget energyTarget : energyTargets) {
			energyTargetDTOs.add(convertEnergyTargetToEnergyTargetDTO(energyTarget,convertCriteria));
		}
		
		return energyTargetDTOs;

	}
	
	public EnergyTargetDTO convertEnergyTargetToEnergyTargetDTO(EnergyTarget energyTarget, EnergyTargetConvertCriteriaDTO convertCriteria) {
		
		EnergyTargetDTO energyTargetDTO = new EnergyTargetDTO();

		energyTargetDTO.setEnergyTargetId(energyTarget.getEnergyTargetId());

		energyTargetDTO.setLocationCode(energyTarget.getLocationCode());

		energyTargetDTO.setPeriodStart(energyTarget.getPeriodStart());

		energyTargetDTO.setPeriodEnd(energyTarget.getPeriodEnd());

		energyTargetDTO.setTargetKwh(energyTarget.getTargetKwh());
		
		return energyTargetDTO;
	}

	public ResultDTO updateEnergyTarget(EnergyTargetDTO energyTargetDTO, RequestDTO requestDTO) {
		
		EnergyTarget energyTarget = energyTargetDao.getById(energyTargetDTO.getEnergyTargetId());
		
		energyTarget.setEnergyTargetId(ControllerUtils.setValue(energyTarget.getEnergyTargetId(), energyTargetDTO.getEnergyTargetId()));
		
		energyTarget.setLocationCode(ControllerUtils.setValue(energyTarget.getLocationCode(), energyTargetDTO.getLocationCode()));
		
		energyTarget.setPeriodStart(ControllerUtils.setValue(energyTarget.getPeriodStart(), energyTargetDTO.getPeriodStart()));
		
		energyTarget.setPeriodEnd(ControllerUtils.setValue(energyTarget.getPeriodEnd(), energyTargetDTO.getPeriodEnd()));
		
		energyTarget.setTargetKwh(ControllerUtils.setValue(energyTarget.getTargetKwh(), energyTargetDTO.getTargetKwh()));

        energyTarget = energyTargetDao.save(energyTarget);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EnergyTargetDTO getEnergyTargetDTOById(Integer energyTargetId) {
	
		EnergyTarget energyTarget = energyTargetDao.getById(energyTargetId);
		
		EnergyTargetConvertCriteriaDTO convertCriteria = new EnergyTargetConvertCriteriaDTO();
		return(this.convertEnergyTargetToEnergyTargetDTO(energyTarget,convertCriteria));
	}

}
