package com.EnergyUsageApp.dao;

import java.util.List;
import java.util.Date;

import com.EnergyUsageApp.dao.GenericDAO;
import com.EnergyUsageApp.domain.EnergyReading;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface EnergyReadingDAO extends GenericDAO<EnergyReading, Integer> {
  
	List<EnergyReading> findAll();
	


}

