package com.EnergyUsageApp.dao;

import java.util.List;
import java.util.Date;

import com.EnergyUsageApp.dao.GenericDAO;
import com.EnergyUsageApp.domain.EnergyCost;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface EnergyCostDAO extends GenericDAO<EnergyCost, Integer> {
  
	List<EnergyCost> findAll();
	


}

