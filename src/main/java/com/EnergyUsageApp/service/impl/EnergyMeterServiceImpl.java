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
import com.EnergyUsageApp.dao.EnergyMeterDAO;
import com.EnergyUsageApp.domain.EnergyMeter;
import com.EnergyUsageApp.dto.EnergyMeterDTO;
import com.EnergyUsageApp.dto.EnergyMeterSearchDTO;
import com.EnergyUsageApp.dto.EnergyMeterPageDTO;
import com.EnergyUsageApp.dto.EnergyMeterConvertCriteriaDTO;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import com.EnergyUsageApp.service.EnergyMeterService;
import com.EnergyUsageApp.util.ControllerUtils;


@Service
public class EnergyMeterServiceImpl extends GenericServiceImpl<EnergyMeter, Integer> implements EnergyMeterService {

    private final static Logger logger = LoggerFactory.getLogger(EnergyMeterServiceImpl.class);

	@Autowired
	EnergyMeterDAO energyMeterDao;

	

	@Override
	public GenericDAO<EnergyMeter, Integer> getDAO() {
		return (GenericDAO<EnergyMeter, Integer>) energyMeterDao;
	}
	
	public List<EnergyMeter> findAll () {
		List<EnergyMeter> energyMeters = energyMeterDao.findAll();
		
		return energyMeters;	
		
	}

	public ResultDTO addEnergyMeter(EnergyMeterDTO energyMeterDTO, RequestDTO requestDTO) {

		EnergyMeter energyMeter = new EnergyMeter();

		energyMeter.setEnergyMeterId(energyMeterDTO.getEnergyMeterId());

		energyMeter.setName(energyMeterDTO.getName());

		energyMeter.setLocationCode(energyMeterDTO.getLocationCode());

		energyMeter.setMeterType(energyMeterDTO.getMeterType());

		energyMeter.setStatus(energyMeterDTO.getStatus());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		energyMeter = energyMeterDao.save(energyMeter);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EnergyMeter> getAllEnergyMeters(Pageable pageable) {
		return energyMeterDao.findAll(pageable);
	}

	public Page<EnergyMeter> getAllEnergyMeters(Specification<EnergyMeter> spec, Pageable pageable) {
		return energyMeterDao.findAll(spec, pageable);
	}

	public ResponseEntity<EnergyMeterPageDTO> getEnergyMeters(EnergyMeterSearchDTO energyMeterSearchDTO) {
	
			Integer energyMeterId = energyMeterSearchDTO.getEnergyMeterId(); 
 			String name = energyMeterSearchDTO.getName(); 
 			String locationCode = energyMeterSearchDTO.getLocationCode(); 
 			String meterType = energyMeterSearchDTO.getMeterType(); 
 			String status = energyMeterSearchDTO.getStatus(); 
 			String sortBy = energyMeterSearchDTO.getSortBy();
			String sortOrder = energyMeterSearchDTO.getSortOrder();
			String searchQuery = energyMeterSearchDTO.getSearchQuery();
			Integer page = energyMeterSearchDTO.getPage();
			Integer size = energyMeterSearchDTO.getSize();

	        Specification<EnergyMeter> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, energyMeterId, "energyMeterId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, locationCode, "locationCode"); 
			
			spec = ControllerUtils.andIfNecessary(spec, meterType, "meterType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("locationCode")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("meterType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<EnergyMeter> energyMeters = this.getAllEnergyMeters(spec, pageable);
		
		//System.out.println(String.valueOf(energyMeters.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(energyMeters.getTotalPages()));
		
		List<EnergyMeter> energyMetersList = energyMeters.getContent();
		
		EnergyMeterConvertCriteriaDTO convertCriteria = new EnergyMeterConvertCriteriaDTO();
		List<EnergyMeterDTO> energyMeterDTOs = this.convertEnergyMetersToEnergyMeterDTOs(energyMetersList,convertCriteria);
		
		EnergyMeterPageDTO energyMeterPageDTO = new EnergyMeterPageDTO();
		energyMeterPageDTO.setEnergyMeters(energyMeterDTOs);
		energyMeterPageDTO.setTotalElements(energyMeters.getTotalElements());
		return ResponseEntity.ok(energyMeterPageDTO);
	}

	public List<EnergyMeterDTO> convertEnergyMetersToEnergyMeterDTOs(List<EnergyMeter> energyMeters, EnergyMeterConvertCriteriaDTO convertCriteria) {
		
		List<EnergyMeterDTO> energyMeterDTOs = new ArrayList<EnergyMeterDTO>();
		
		for (EnergyMeter energyMeter : energyMeters) {
			energyMeterDTOs.add(convertEnergyMeterToEnergyMeterDTO(energyMeter,convertCriteria));
		}
		
		return energyMeterDTOs;

	}
	
	public EnergyMeterDTO convertEnergyMeterToEnergyMeterDTO(EnergyMeter energyMeter, EnergyMeterConvertCriteriaDTO convertCriteria) {
		
		EnergyMeterDTO energyMeterDTO = new EnergyMeterDTO();

		energyMeterDTO.setEnergyMeterId(energyMeter.getEnergyMeterId());

		energyMeterDTO.setName(energyMeter.getName());

		energyMeterDTO.setLocationCode(energyMeter.getLocationCode());

		energyMeterDTO.setMeterType(energyMeter.getMeterType());

		energyMeterDTO.setStatus(energyMeter.getStatus());
		
		return energyMeterDTO;
	}

	public ResultDTO updateEnergyMeter(EnergyMeterDTO energyMeterDTO, RequestDTO requestDTO) {
		
		EnergyMeter energyMeter = energyMeterDao.getById(energyMeterDTO.getEnergyMeterId());
		
		energyMeter.setEnergyMeterId(ControllerUtils.setValue(energyMeter.getEnergyMeterId(), energyMeterDTO.getEnergyMeterId()));
		
		energyMeter.setName(ControllerUtils.setValue(energyMeter.getName(), energyMeterDTO.getName()));
		
		energyMeter.setLocationCode(ControllerUtils.setValue(energyMeter.getLocationCode(), energyMeterDTO.getLocationCode()));
		
		energyMeter.setMeterType(ControllerUtils.setValue(energyMeter.getMeterType(), energyMeterDTO.getMeterType()));
		
		energyMeter.setStatus(ControllerUtils.setValue(energyMeter.getStatus(), energyMeterDTO.getStatus()));

        energyMeter = energyMeterDao.save(energyMeter);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EnergyMeterDTO getEnergyMeterDTOById(Integer energyMeterId) {
	
		EnergyMeter energyMeter = energyMeterDao.getById(energyMeterId);
		
		EnergyMeterConvertCriteriaDTO convertCriteria = new EnergyMeterConvertCriteriaDTO();
		return(this.convertEnergyMeterToEnergyMeterDTO(energyMeter,convertCriteria));
	}

}
