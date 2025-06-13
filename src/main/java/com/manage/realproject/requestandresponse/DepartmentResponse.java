package com.manage.realproject.requestandresponse;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DepartmentResponse {

	Long id;

	String name;

	String description;

}