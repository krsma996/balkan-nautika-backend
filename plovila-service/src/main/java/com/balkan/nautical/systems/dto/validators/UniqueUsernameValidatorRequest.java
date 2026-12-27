package com.balkan.nautical.systems.dto.validators;

import lombok.Data;

@Data
public class UniqueUsernameValidatorRequest {

    private String username;

    public UniqueUsernameValidatorRequest() {
    }

    public UniqueUsernameValidatorRequest(String username) {
        this.username = username;

    }

}
