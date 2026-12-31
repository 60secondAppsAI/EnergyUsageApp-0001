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

import com.EnergyUsageApp.domain.EnergyTarget;
import com.EnergyUsageApp.dto.EnergyTargetDTO;
import com.EnergyUsageApp.dto.EnergyTargetSearchDTO;
import com.EnergyUsageApp.dto.EnergyTargetPageDTO;
import com.EnergyUsageApp.service.EnergyTargetService;
import com.EnergyUsageApp.dto.common.RequestDTO;
import com.EnergyUsageApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/energyTarget")
@RestController
public class EnergyTargetController {

	private final static Logger logger = LoggerFactory.getLogger(EnergyTargetController.class);

	@Autowired
	EnergyTargetService energyTargetService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<EnergyTarget> getAll() {

		List<EnergyTarget> energyTargets = energyTargetService.findAll();
		
		return energyTargets;	
	}

	@GetMapping(value = "/{energyTargetId}")
	@ResponseBody
	public EnergyTargetDTO getEnergyTarget(@PathVariable Integer energyTargetId) {
		
		return (energyTargetService.getEnergyTargetDTOById(energyTargetId));
	}

 	@RequestMapping(value = "/addEnergyTarget", method = RequestMethod.POST)
	public ResponseEntity<?> addEnergyTarget(@RequestBody EnergyTargetDTO energyTargetDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyTargetService.addEnergyTarget(energyTargetDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/energyTargets")
	public ResponseEntity<EnergyTargetPageDTO> getEnergyTargets(EnergyTargetSearchDTO energyTargetSearchDTO) {
 
		return energyTargetService.getEnergyTargets(energyTargetSearchDTO);
	}	

	@RequestMapping(value = "/updateEnergyTarget", method = RequestMethod.POST)
	public ResponseEntity<?> updateEnergyTarget(@RequestBody EnergyTargetDTO energyTargetDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = energyTargetService.updateEnergyTarget(energyTargetDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
