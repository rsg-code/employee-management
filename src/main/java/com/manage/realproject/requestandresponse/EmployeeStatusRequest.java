package com.manage.realproject.requestandresponse;

import javax.validation.constraints.NotNull;

import com.manage.realproject.constants.enums.StatusEnum;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmployeeStatusRequest {
	@NotNull
	Long id;

	StatusEnum statusEnum;

}
