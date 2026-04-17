package com.incapp.dto;

import java.sql.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class WearableDailySummaryRequest {
	private String userEmail;
	private Date summaryDate;
	private Integer steps;
	private Integer calories;
	private Integer sleepMinutes;
	private Double distanceKm;
	private Integer heartRateAvg;
}

