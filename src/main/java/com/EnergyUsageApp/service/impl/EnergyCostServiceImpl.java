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
import com.EnergyUsageApp.dao.EnergyCostDAO;
import com.EnergyUsageApp.domain.EnergyCost;
import com.EnergyUsageApp.dto.EnergyCostDTO;
import com.EnergyUsageApp.dto.EnergyCostSearchDTO;
import com.EnergyUsageApp.dto.EnergyCostPageDTO;
import com.EnergyUsageApp.dto.EnergyCostConvertCriteriaDTO;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;
import com.EnergyUsageApp.service.EnergyCostService;
import com.EnergyUsageApp.util.ControllerUtils;


@Service
public class EnergyCostServiceImpl extends GenericServiceImpl<EnergyCost, Integer> implements EnergyCostService {

    private final static Logger logger = LoggerFactory.getLogger(EnergyCostServiceImpl.class);

	@Autowired
	EnergyCostDAO energyCostDao;

	

	@Override
	public GenericDAO<EnergyCost, Integer> getDAO() {
		return (GenericDAO<EnergyCost, Integer>) energyCostDao;
	}
	
	public List<EnergyCost> findAll () {
		List<EnergyCost> energyCosts = energyCostDao.findAll();
		
		return energyCosts;	
		
	}

	public ResultDTO addEnergyCost(EnergyCostDTO energyCostDTO, RequestDTO requestDTO) {

		EnergyCost energyCost = new EnergyCost();

		energyCost.setEnergyCostId(energyCostDTO.getEnergyCostId());

		energyCost.setEnergyMeterId(energyCostDTO.getEnergyMeterId());

		energyCost.setPeriodStart(energyCostDTO.getPeriodStart());

		energyCost.setPeriodEnd(energyCostDTO.getPeriodEnd());

		energyCost.setTotalCost(energyCostDTO.getTotalCost());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		energyCost = energyCostDao.save(energyCost);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<EnergyCost> getAllEnergyCosts(Pageable pageable) {
		return energyCostDao.findAll(pageable);
	}

	public Page<EnergyCost> getAllEnergyCosts(Specification<EnergyCost> spec, Pageable pageable) {
		return energyCostDao.findAll(spec, pageable);
	}

	public ResponseEntity<EnergyCostPageDTO> getEnergyCosts(EnergyCostSearchDTO energyCostSearchDTO) {
	
			Integer energyCostId = energyCostSearchDTO.getEnergyCostId(); 
 			Integer energyMeterId = energyCostSearchDTO.getEnergyMeterId(); 
 			Date periodStart = energyCostSearchDTO.getPeriodStart();
 			Date periodEnd = energyCostSearchDTO.getPeriodEnd();
  			String sortBy = energyCostSearchDTO.getSortBy();
			String sortOrder = energyCostSearchDTO.getSortOrder();
			String searchQuery = energyCostSearchDTO.getSearchQuery();
			Integer page = energyCostSearchDTO.getPage();
			Integer size = energyCostSearchDTO.getSize();

	        Specification<EnergyCost> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, energyCostId, "energyCostId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, energyMeterId, "energyMeterId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, periodStart, "periodStart");
			
			spec = ControllerUtils.andIfNecessary(spec, periodEnd, "periodEnd");
			
			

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

		Page<EnergyCost> energyCosts = this.getAllEnergyCosts(spec, pageable);
		
		//System.out.println(String.valueOf(energyCosts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(energyCosts.getTotalPages()));
		
		List<EnergyCost> energyCostsList = energyCosts.getContent();
		
		EnergyCostConvertCriteriaDTO convertCriteria = new EnergyCostConvertCriteriaDTO();
		List<EnergyCostDTO> energyCostDTOs = this.convertEnergyCostsToEnergyCostDTOs(energyCostsList,convertCriteria);
		
		EnergyCostPageDTO energyCostPageDTO = new EnergyCostPageDTO();
		energyCostPageDTO.setEnergyCosts(energyCostDTOs);
		energyCostPageDTO.setTotalElements(energyCosts.getTotalElements());
		return ResponseEntity.ok(energyCostPageDTO);
	}

	public List<EnergyCostDTO> convertEnergyCostsToEnergyCostDTOs(List<EnergyCost> energyCosts, EnergyCostConvertCriteriaDTO convertCriteria) {
		
		List<EnergyCostDTO> energyCostDTOs = new ArrayList<EnergyCostDTO>();
		
		for (EnergyCost energyCost : energyCosts) {
			energyCostDTOs.add(convertEnergyCostToEnergyCostDTO(energyCost,convertCriteria));
		}
		
		return energyCostDTOs;

	}
	
	public EnergyCostDTO convertEnergyCostToEnergyCostDTO(EnergyCost energyCost, EnergyCostConvertCriteriaDTO convertCriteria) {
		
		EnergyCostDTO energyCostDTO = new EnergyCostDTO();

		energyCostDTO.setEnergyCostId(energyCost.getEnergyCostId());

		energyCostDTO.setEnergyMeterId(energyCost.getEnergyMeterId());

		energyCostDTO.setPeriodStart(energyCost.getPeriodStart());

		energyCostDTO.setPeriodEnd(energyCost.getPeriodEnd());

		energyCostDTO.setTotalCost(energyCost.getTotalCost());
		
		return energyCostDTO;
	}

	public ResultDTO updateEnergyCost(EnergyCostDTO energyCostDTO, RequestDTO requestDTO) {
		
		EnergyCost energyCost = energyCostDao.getById(energyCostDTO.getEnergyCostId());
		
		energyCost.setEnergyCostId(ControllerUtils.setValue(energyCost.getEnergyCostId(), energyCostDTO.getEnergyCostId()));
		
		energyCost.setEnergyMeterId(ControllerUtils.setValue(energyCost.getEnergyMeterId(), energyCostDTO.getEnergyMeterId()));
		
		energyCost.setPeriodStart(ControllerUtils.setValue(energyCost.getPeriodStart(), energyCostDTO.getPeriodStart()));
		
		energyCost.setPeriodEnd(ControllerUtils.setValue(energyCost.getPeriodEnd(), energyCostDTO.getPeriodEnd()));
		
		energyCost.setTotalCost(ControllerUtils.setValue(energyCost.getTotalCost(), energyCostDTO.getTotalCost()));

        energyCost = energyCostDao.save(energyCost);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public EnergyCostDTO getEnergyCostDTOById(Integer energyCostId) {
	
		EnergyCost energyCost = energyCostDao.getById(energyCostId);
		
		EnergyCostConvertCriteriaDTO convertCriteria = new EnergyCostConvertCriteriaDTO();
		return(this.convertEnergyCostToEnergyCostDTO(energyCost,convertCriteria));
	}

}
