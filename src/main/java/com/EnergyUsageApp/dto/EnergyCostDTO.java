package com.EnergyUsageApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class EnergyCostDTO {

	private Integer energyCostId;

	private Integer energyMeterId;

	private Date periodStart;

	private Date periodEnd;

	private Double totalCost;






}
