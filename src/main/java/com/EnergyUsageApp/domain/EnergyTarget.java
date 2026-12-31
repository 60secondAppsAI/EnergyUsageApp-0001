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
@Table(name="energy_targets")
@Getter @Setter @NoArgsConstructor
public class EnergyTarget {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="energy_target_id")
	private Integer energyTargetId;
    
  	@Column(name="location_code")
	private String locationCode;
    
  	@Column(name="period_start")
	private Date periodStart;
    
  	@Column(name="period_end")
	private Date periodEnd;
    
  	@Column(name="target_kwh")
	private Double targetKwh;
    

}
