CREATE DATABASE IF NOT EXISTS EnergyUsageApp;

CREATE TABLE EnergyUsageApp.energy_meters (
    `energy_meter_id` INT AUTO_INCREMENT,
    `name` VARCHAR(255),
    `location_code` VARCHAR(255),
    `meter_type` VARCHAR(255),
    `status` VARCHAR(255),
PRIMARY KEY (energy_meter_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE EnergyUsageApp.energy_readings (
    `energy_reading_id` INT AUTO_INCREMENT,
    `energy_meter_id` INT,
    `energy_kwh` DOUBLE,
    `demand_kw` DOUBLE,
    `recorded_at` DATETIME,
PRIMARY KEY (energy_reading_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE EnergyUsageApp.energy_targets (
    `energy_target_id` INT AUTO_INCREMENT,
    `location_code` VARCHAR(255),
    `period_start` DATETIME,
    `period_end` DATETIME,
    `target_kwh` DOUBLE,
PRIMARY KEY (energy_target_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE EnergyUsageApp.energy_costs (
    `energy_cost_id` INT AUTO_INCREMENT,
    `energy_meter_id` INT,
    `period_start` DATETIME,
    `period_end` DATETIME,
    `total_cost` DOUBLE,
PRIMARY KEY (energy_cost_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;
