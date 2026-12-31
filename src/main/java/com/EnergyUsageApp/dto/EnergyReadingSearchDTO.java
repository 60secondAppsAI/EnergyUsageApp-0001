package com.EnergyUsageApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EnergyReadingSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer energyReadingId;
	
	private Integer energyMeterId;
	
	private Double energyKwh;
	
	private Double demandKw;
	
	private Date recordedAt;
	
}
