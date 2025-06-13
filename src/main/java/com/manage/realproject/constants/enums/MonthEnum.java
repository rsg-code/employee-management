package com.manage.realproject.constants.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum MonthEnum {
	
	CURRENT_MONTH("Current Month"), 
	PREVIOUS_MONTH("Previous Month");

	String displayName;
}
