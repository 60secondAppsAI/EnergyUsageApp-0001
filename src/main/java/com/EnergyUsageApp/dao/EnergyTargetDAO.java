package com.EnergyUsageApp.dao;

import java.util.List;
import java.util.Date;

import com.EnergyUsageApp.dao.GenericDAO;
import com.EnergyUsageApp.domain.EnergyTarget;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface EnergyTargetDAO extends GenericDAO<EnergyTarget, Integer> {
  
	List<EnergyTarget> findAll();
	


}

