package com.EnergyUsageApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.EnergyUsageApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.EnergyUsageApp.domain.EnergyMeter;
import com.EnergyUsageApp.dto.EnergyMeterDTO;
import com.EnergyUsageApp.dto.EnergyMeterSearchDTO;
import com.EnergyUsageApp.dto.EnergyMeterPageDTO;
import com.EnergyUsageApp.service.EnergyMeterService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/energyMeter")
@RestController
public class EnergyMeterController {

	private final static Logger logger = LoggerFactory.getLogger(EnergyMeterController.class);

	@Autowired
	EnergyMeterService energyMeterService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EnergyMeter> getAll() {

		List<EnergyMeter> energyMeters = energyMeterService.findAll();
		
		return energyMeters;	
	}

	@GetMapping(value = "/{energyMeterId}")
	@ResponseBody
	public EnergyMeterDTO getEnergyMeter(@PathVariable Integer energyMeterId) {
		
		return (energyMeterService.getEnergyMeterDTOById(energyMeterId));
	}

 	@RequestMapping(value = "/addEnergyMeter", method = RequestMethod.POST)
	public ResponseEntity<?> addEnergyMeter(@RequestBody EnergyMeterDTO energyMeterDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyMeterService.addEnergyMeter(energyMeterDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/energyMeters")
	public ResponseEntity<EnergyMeterPageDTO> getEnergyMeters(EnergyMeterSearchDTO energyMeterSearchDTO) {
 
		return energyMeterService.getEnergyMeters(energyMeterSearchDTO);
	}	

	@RequestMapping(value = "/updateEnergyMeter", method = RequestMethod.POST)
	public ResponseEntity<?> updateEnergyMeter(@RequestBody EnergyMeterDTO energyMeterDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyMeterService.updateEnergyMeter(energyMeterDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
