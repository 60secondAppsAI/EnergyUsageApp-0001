package com.EnergyUsageApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class EnergyMeterDTO {

	private Integer energyMeterId;

	private String name;

	private String locationCode;

	private String meterType;

	private String status;






}
