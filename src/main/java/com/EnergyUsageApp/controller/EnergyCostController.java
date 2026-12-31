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

import com.EnergyUsageApp.domain.EnergyCost;
import com.EnergyUsageApp.dto.EnergyCostDTO;
import com.EnergyUsageApp.dto.EnergyCostSearchDTO;
import com.EnergyUsageApp.dto.EnergyCostPageDTO;
import com.EnergyUsageApp.service.EnergyCostService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/energyCost")
@RestController
public class EnergyCostController {

	private final static Logger logger = LoggerFactory.getLogger(EnergyCostController.class);

	@Autowired
	EnergyCostService energyCostService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EnergyCost> getAll() {

		List<EnergyCost> energyCosts = energyCostService.findAll();
		
		return energyCosts;	
	}

	@GetMapping(value = "/{energyCostId}")
	@ResponseBody
	public EnergyCostDTO getEnergyCost(@PathVariable Integer energyCostId) {
		
		return (energyCostService.getEnergyCostDTOById(energyCostId));
	}

 	@RequestMapping(value = "/addEnergyCost", method = RequestMethod.POST)
	public ResponseEntity<?> addEnergyCost(@RequestBody EnergyCostDTO energyCostDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyCostService.addEnergyCost(energyCostDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/energyCosts")
	public ResponseEntity<EnergyCostPageDTO> getEnergyCosts(EnergyCostSearchDTO energyCostSearchDTO) {
 
		return energyCostService.getEnergyCosts(energyCostSearchDTO);
	}	

	@RequestMapping(value = "/updateEnergyCost", method = RequestMethod.POST)
	public ResponseEntity<?> updateEnergyCost(@RequestBody EnergyCostDTO energyCostDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyCostService.updateEnergyCost(energyCostDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
