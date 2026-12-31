package com.EnergyUsageApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EnergyMeterSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer energyMeterId;
	
	private String name;
	
	private String locationCode;
	
	private String meterType;
	
	private String status;
	
}
