package com.EnergyUsageApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class EnergyReadingDTO {

	private Integer energyReadingId;

	private Integer energyMeterId;

	private Double energyKwh;

	private Double demandKw;

	private Date recordedAt;






}
