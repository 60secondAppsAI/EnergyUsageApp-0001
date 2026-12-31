package com.EnergyUsageApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="energy_meters")
@Getter @Setter @NoArgsConstructor
public class EnergyMeter {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="energy_meter_id")
	private Integer energyMeterId;
    
  	@Column(name="name")
	private String name;
    
  	@Column(name="location_code")
	private String locationCode;
    
  	@Column(name="meter_type")
	private String meterType;
    
  	@Column(name="status")
	private String status;
    

}
