package com.EnergyUsageApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseEnergyCostDTO {

	private Integer ownerId;

	private Integer energyCostId;

	private Integer energyCostStatus;
	
	private Integer nextOrPrevious;
}

