package com.EnergyUsageApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEnergyMeterDTO {

	private Integer ownerId;

	private Integer energyMeterId;

	private Integer energyMeterStatus;
	
	private Integer nextOrPrevious;
}

