package com.EnergyUsageApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EnergyCostSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer energyCostId;
	
	private Integer energyMeterId;
	
	private Date periodStart;
	
	private Date periodEnd;
	
	private Double totalCost;
	
}
