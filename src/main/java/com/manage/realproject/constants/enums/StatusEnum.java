package com.manage.realproject.constants.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor

public enum StatusEnum {
	ACTIVE("Active"), INACTIVE("InActive");

	StatusEnum(String string) {
	}
}