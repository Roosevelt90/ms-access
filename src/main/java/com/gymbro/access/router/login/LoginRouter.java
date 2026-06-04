package com.gymbro.access.router.login;

import static com.gymbro.access.router.constant.RouterEndpointConstants.BASE;
import static com.gymbro.access.router.constant.RouterEndpointConstants.LOGIN;

import com.gymbro.access.router.dto.login.LoginRequestDto;
import com.gymbro.access.router.dto.login.LoginResponseDto;
import com.gymbro.access.router.swagger.AccessSwagger;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(BASE)
public class LoginRouter extends AccessSwagger {

  @PostMapping(LOGIN)
  public ResponseEntity<LoginResponseDto> login(LoginRequestDto loginRequestDto) {
    log.info("loginRequestDto: {}", loginRequestDto);

    return ResponseEntity.ok(LoginResponseDto.builder().token(UUID.randomUUID().toString()).build()).build();
  }

}
