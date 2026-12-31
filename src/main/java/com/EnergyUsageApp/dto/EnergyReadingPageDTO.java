package com.EnergyUsageApp.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EnergyReadingPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<EnergyReadingDTO> energyReadings;
}





