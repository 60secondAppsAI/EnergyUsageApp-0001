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

import com.EnergyUsageApp.domain.EnergyReading;
import com.EnergyUsageApp.dto.EnergyReadingDTO;
import com.EnergyUsageApp.dto.EnergyReadingSearchDTO;
import com.EnergyUsageApp.dto.EnergyReadingPageDTO;
import com.EnergyUsageApp.service.EnergyReadingService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/energyReading")
@RestController
public class EnergyReadingController {

	private final static Logger logger = LoggerFactory.getLogger(EnergyReadingController.class);

	@Autowired
	EnergyReadingService energyReadingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EnergyReading> getAll() {

		List<EnergyReading> energyReadings = energyReadingService.findAll();
		
		return energyReadings;	
	}

	@GetMapping(value = "/{energyReadingId}")
	@ResponseBody
	public EnergyReadingDTO getEnergyReading(@PathVariable Integer energyReadingId) {
		
		return (energyReadingService.getEnergyReadingDTOById(energyReadingId));
	}

 	@RequestMapping(value = "/addEnergyReading", method = RequestMethod.POST)
	public ResponseEntity<?> addEnergyReading(@RequestBody EnergyReadingDTO energyReadingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyReadingService.addEnergyReading(energyReadingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/energyReadings")
	public ResponseEntity<EnergyReadingPageDTO> getEnergyReadings(EnergyReadingSearchDTO energyReadingSearchDTO) {
 
		return energyReadingService.getEnergyReadings(energyReadingSearchDTO);
	}	

	@RequestMapping(value = "/updateEnergyReading", method = RequestMethod.POST)
	public ResponseEntity<?> updateEnergyReading(@RequestBody EnergyReadingDTO energyReadingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyReadingService.updateEnergyReading(energyReadingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
