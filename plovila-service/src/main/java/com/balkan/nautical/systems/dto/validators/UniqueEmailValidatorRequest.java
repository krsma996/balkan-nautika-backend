package com.balkan.nautical.systems.dto.validators;

import lombok.Data;

@Data
public class UniqueEmailValidatorRequest {

    private String email;

    public UniqueEmailValidatorRequest() {
    }

    public UniqueEmailValidatorRequest(String email) {
        this.email = email;

    }
}
