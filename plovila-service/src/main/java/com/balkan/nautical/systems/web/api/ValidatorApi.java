package com.balkan.nautical.systems.web.api;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.balkan.nautical.systems.dto.validators.UniqueEmailValidatorRequest;
import com.balkan.nautical.systems.dto.validators.UniqueUsernameValidatorRequest;
import com.balkan.nautical.systems.utils.ApiResponseCodeMessages;
import com.balkan.nautical.systems.validation.ValidationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Validated
@Tag(name = "validators", description = "the validators API")
@RequestMapping(value = "/validators")
@SecurityRequirement(name = "security_auth")
public interface ValidatorApi {

    @Operation()
    @ApiResponses(value = {
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_200, description = "OK"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_400, description = "Bad request, invalid input or parameters"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403, description = "Forbidden"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500, description = "Internal error, something went wrong")})
    @PutMapping(value = "/users/uniqueusername", produces = { "application/json" })
    ResponseEntity<ValidationResponse> uniqueUsername(@Parameter(description =  "User unique username", required=true) @RequestBody UniqueUsernameValidatorRequest validationRequest);

    @Operation()
    @ApiResponses(value = {
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_200, description = "OK"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_400, description = "Bad request, invalid input or parameters"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403, description = "Forbidden"),
            @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500, description = "Internal error, something went wrong")})
    @PutMapping(value = "/users/uniqueemail", produces = { "application/json" })
    ResponseEntity<ValidationResponse> uniqueEmail(@Parameter(description =  "User unique email", required=true) @RequestBody UniqueEmailValidatorRequest validationRequest);

}
