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
import com.EnergyUsageApp.dao.EnergyReadingDAO;
import com.EnergyUsageApp.domain.EnergyReading;
import com.EnergyUsageApp.dto.EnergyReadingDTO;
import com.EnergyUsageApp.dto.EnergyReadingSearchDTO;
import com.EnergyUsageApp.dto.EnergyReadingPageDTO;
import com.EnergyUsageApp.dto.EnergyReadingConvertCriteriaDTO;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import com.EnergyUsageApp.service.EnergyReadingService;
import com.EnergyUsageApp.util.ControllerUtils;


@Service
public class EnergyReadingServiceImpl extends GenericServiceImpl<EnergyReading, Integer> implements EnergyReadingService {

    private final static Logger logger = LoggerFactory.getLogger(EnergyReadingServiceImpl.class);

	@Autowired
	EnergyReadingDAO energyReadingDao;

	

	@Override
	public GenericDAO<EnergyReading, Integer> getDAO() {
		return (GenericDAO<EnergyReading, Integer>) energyReadingDao;
	}
	
	public List<EnergyReading> findAll () {
		List<EnergyReading> energyReadings = energyReadingDao.findAll();
		
		return energyReadings;	
		
	}

	public ResultDTO addEnergyReading(EnergyReadingDTO energyReadingDTO, RequestDTO requestDTO) {

		EnergyReading energyReading = new EnergyReading();

		energyReading.setEnergyReadingId(energyReadingDTO.getEnergyReadingId());

		energyReading.setEnergyMeterId(energyReadingDTO.getEnergyMeterId());

		energyReading.setEnergyKwh(energyReadingDTO.getEnergyKwh());

		energyReading.setDemandKw(energyReadingDTO.getDemandKw());

		energyReading.setRecordedAt(energyReadingDTO.getRecordedAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		energyReading = energyReadingDao.save(energyReading);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EnergyReading> getAllEnergyReadings(Pageable pageable) {
		return energyReadingDao.findAll(pageable);
	}

	public Page<EnergyReading> getAllEnergyReadings(Specification<EnergyReading> spec, Pageable pageable) {
		return energyReadingDao.findAll(spec, pageable);
	}

	public ResponseEntity<EnergyReadingPageDTO> getEnergyReadings(EnergyReadingSearchDTO energyReadingSearchDTO) {
	
			Integer energyReadingId = energyReadingSearchDTO.getEnergyReadingId(); 
 			Integer energyMeterId = energyReadingSearchDTO.getEnergyMeterId(); 
   			Date recordedAt = energyReadingSearchDTO.getRecordedAt();
 			String sortBy = energyReadingSearchDTO.getSortBy();
			String sortOrder = energyReadingSearchDTO.getSortOrder();
			String searchQuery = energyReadingSearchDTO.getSearchQuery();
			Integer page = energyReadingSearchDTO.getPage();
			Integer size = energyReadingSearchDTO.getSize();

	        Specification<EnergyReading> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, energyReadingId, "energyReadingId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, energyMeterId, "energyMeterId"); 
			
			
			
			spec = ControllerUtils.andIfNecessary(spec, recordedAt, "recordedAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<EnergyReading> energyReadings = this.getAllEnergyReadings(spec, pageable);
		
		//System.out.println(String.valueOf(energyReadings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(energyReadings.getTotalPages()));
		
		List<EnergyReading> energyReadingsList = energyReadings.getContent();
		
		EnergyReadingConvertCriteriaDTO convertCriteria = new EnergyReadingConvertCriteriaDTO();
		List<EnergyReadingDTO> energyReadingDTOs = this.convertEnergyReadingsToEnergyReadingDTOs(energyReadingsList,convertCriteria);
		
		EnergyReadingPageDTO energyReadingPageDTO = new EnergyReadingPageDTO();
		energyReadingPageDTO.setEnergyReadings(energyReadingDTOs);
		energyReadingPageDTO.setTotalElements(energyReadings.getTotalElements());
		return ResponseEntity.ok(energyReadingPageDTO);
	}

	public List<EnergyReadingDTO> convertEnergyReadingsToEnergyReadingDTOs(List<EnergyReading> energyReadings, EnergyReadingConvertCriteriaDTO convertCriteria) {
		
		List<EnergyReadingDTO> energyReadingDTOs = new ArrayList<EnergyReadingDTO>();
		
		for (EnergyReading energyReading : energyReadings) {
			energyReadingDTOs.add(convertEnergyReadingToEnergyReadingDTO(energyReading,convertCriteria));
		}
		
		return energyReadingDTOs;

	}
	
	public EnergyReadingDTO convertEnergyReadingToEnergyReadingDTO(EnergyReading energyReading, EnergyReadingConvertCriteriaDTO convertCriteria) {
		
		EnergyReadingDTO energyReadingDTO = new EnergyReadingDTO();

		energyReadingDTO.setEnergyReadingId(energyReading.getEnergyReadingId());

		energyReadingDTO.setEnergyMeterId(energyReading.getEnergyMeterId());

		energyReadingDTO.setEnergyKwh(energyReading.getEnergyKwh());

		energyReadingDTO.setDemandKw(energyReading.getDemandKw());

		energyReadingDTO.setRecordedAt(energyReading.getRecordedAt());
		
		return energyReadingDTO;
	}

	public ResultDTO updateEnergyReading(EnergyReadingDTO energyReadingDTO, RequestDTO requestDTO) {
		
		EnergyReading energyReading = energyReadingDao.getById(energyReadingDTO.getEnergyReadingId());
		
		energyReading.setEnergyReadingId(ControllerUtils.setValue(energyReading.getEnergyReadingId(), energyReadingDTO.getEnergyReadingId()));
		
		energyReading.setEnergyMeterId(ControllerUtils.setValue(energyReading.getEnergyMeterId(), energyReadingDTO.getEnergyMeterId()));
		
		energyReading.setEnergyKwh(ControllerUtils.setValue(energyReading.getEnergyKwh(), energyReadingDTO.getEnergyKwh()));
		
		energyReading.setDemandKw(ControllerUtils.setValue(energyReading.getDemandKw(), energyReadingDTO.getDemandKw()));
		
		energyReading.setRecordedAt(ControllerUtils.setValue(energyReading.getRecordedAt(), energyReadingDTO.getRecordedAt()));

        energyReading = energyReadingDao.save(energyReading);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EnergyReadingDTO getEnergyReadingDTOById(Integer energyReadingId) {
	
		EnergyReading energyReading = energyReadingDao.getById(energyReadingId);
		
		EnergyReadingConvertCriteriaDTO convertCriteria = new EnergyReadingConvertCriteriaDTO();
		return(this.convertEnergyReadingToEnergyReadingDTO(energyReading,convertCriteria));
	}

}
