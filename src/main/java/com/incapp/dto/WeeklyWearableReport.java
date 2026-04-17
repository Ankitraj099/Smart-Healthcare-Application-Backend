package com.incapp.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class WeeklyWearableReport {
	private String userEmail;
	private Date startDate;
	private Date endDate;

	private int daysWithData;

	private Integer totalSteps;
	private Double avgSteps;

	private Integer totalSleepMinutes;
	private Double avgSleepMinutes;

	private Integer avgHeartRateAvg;
	private Integer totalCalories;
	private Double totalDistanceKm;
}

