package com.balkan.nautical.systems.validation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.Data;

@Data
public class ValidationResponse {

	private Boolean valid;
	private List<String> errors;

	public ValidationResponse(Boolean valid, List<String> errors) {
		this.valid = valid;
		this.errors = errors;
	};

	public static ValidationResponse valid() {
		return new ValidationResponse(true, null);
	};

	public static ValidationResponse invalid(String... errors) {
		return new ValidationResponse(false, Arrays.asList(errors));
	};

	public ValidationResponse merge(ValidationResponse validationResponse) {
		boolean valid = this.valid && validationResponse.valid;
		List<String> errors = this.errors == null ? new ArrayList<String>() : new ArrayList<String>(this.errors);
		
		if(validationResponse.errors != null) {
			errors.addAll(validationResponse.errors);
		}
		return new ValidationResponse(valid, errors);
	};
	
	public ValidationResponse mergeMulti(ValidationResponse ...validationResponses) {
		ValidationResponse result = this;
		for(ValidationResponse response : validationResponses) {
			result = result.merge(response);
		}
		return result;
	};


}

