package com.EnergyUsageApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEnergyReadingDTO {

	private Integer ownerId;

	private Integer energyReadingId;

	private Integer energyReadingStatus;
	
	private Integer nextOrPrevious;
}

