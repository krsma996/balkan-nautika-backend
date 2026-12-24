package com.balkan.nautical.systems.web.api;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.balkan.nautical.systems.dto.UserAccountRecordDTO;
import com.balkan.nautical.systems.errors.RestError;
import com.balkan.nautical.systems.utils.ApiResponseCodeMessages;
import com.balkan.nautical.systems.utils.ApplicationConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;





/*
 * 
 * @author Nikola Krsmanovic
 * User API main entry point
 *  
 */



@Validated
@Tag(name = ApplicationConstants.USER_API_TAG,  description = "The API for managing main User Account  ")
public interface UserApi {

	
	@Operation(summary = "Create user" , description = "Sync user with keyloack and create in locale DB")
	@ApiResponses(value = {
			@ApiResponse(responseCode = ApiResponseCodeMessages.CODE_200 , description = "OK", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = UserAccountRecordDTO.class))),
			@ApiResponse(responseCode = ApiResponseCodeMessages.CODE_400,  description = "Bad request, invalid input or parameters", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403,  description = "Forbidden", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_404,  description = "Resource not found, invalid key", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500,  description = "Internal error, something went wrong", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))) })
	@PostMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<UserAccountRecordDTO> create(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt);
	
	
	@Operation(summary = "Update user", description = "Update user in Keycloak and in local DB")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_200, description = "OK", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = UserAccountRecordDTO.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_400, description = "Bad request, invalid input or parameters", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403, description = "Forbidden", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_404, description = "Resource not found, invalid key", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500, description = "Internal error, something went wrong", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))) })
	@PutMapping(value = "/users/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<UserAccountRecordDTO> update(
	        @Parameter(description = "User id", required = true) @PathVariable("id") Long id,
	        @Valid @RequestBody UserAccountRecordDTO request);


	@Operation(summary = "Delete user", description = "Delete user in Keycloak and in local DB")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_204, description = "User deleted", content = @Content),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_400, description = "Bad request, invalid input or parameters", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403, description = "Forbidden", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_404, description = "Resource not found, invalid key", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500, description = "Internal error, something went wrong", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))) })
	@DeleteMapping("/users/{id}")
	ResponseEntity<Void> delete(
	        @Parameter(description = "User id", required = true) @PathVariable("id") Long id);


	@Operation(summary = "Synchronize users", description = "Synchronize all users from Keycloak to local DB")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_204, description = "Users synchronized", content = @Content),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_403, description = "Forbidden", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))),
	        @ApiResponse(responseCode = ApiResponseCodeMessages.CODE_500, description = "Internal error, something went wrong", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = RestError.class))) })
	@PostMapping("/users/synchronization")
	ResponseEntity<Void> synchronize();
	
	
	
}
