package com.gymbro.access.router.swagger;


import static com.gymbro.access.router.constant.SwaggerConstants.NOT_FOUND_VALUE;
import static com.gymbro.access.router.constant.SwaggerConstants.OK_VALUE;

import com.gymbro.access.core.exception.ApiError;
import com.gymbro.access.router.dto.login.LoginRequestDto;
import com.gymbro.access.router.dto.login.LoginResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@Tag(name = "Access", description = "Endpoints")
@ApiResponses({
    @ApiResponse(
        responseCode = NOT_FOUND_VALUE,
        content =
        @Content(
            mediaType = MediaType.APPLICATION_JSON_VALUE,
            schema = @Schema(implementation = ApiError.class)))
})
public class AccessSwagger {

        @Operation(
            summary = "Login",
            description =
                "..")
        @ApiResponses({
            @ApiResponse(
                responseCode = OK_VALUE,
                description =
                    "Login success",
                content =
                @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = UUID.class)))
        })
        public ResponseEntity<LoginResponseDto> login(
            @RequestBody(
                description =
                    "....",
                required = true,
                content = {
                    @Content(
                        mediaType = MediaType.APPLICATION_JSON_VALUE)
                })
            @Valid
            LoginRequestDto loginRequestDto ) {
                return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();
        }
}
