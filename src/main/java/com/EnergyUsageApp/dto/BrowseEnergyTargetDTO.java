package com.EnergyUsageApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEnergyTargetDTO {

	private Integer ownerId;

	private Integer energyTargetId;

	private Integer energyTargetStatus;
	
	private Integer nextOrPrevious;
}

