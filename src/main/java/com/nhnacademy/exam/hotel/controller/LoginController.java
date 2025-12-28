package com.nhnacademy.exam.hotel.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nhnacademy.exam.hotel.dto.AuthResponse;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Slf4j
@Controller
@RequiredArgsConstructor
public class LoginController {

    private final ObjectMapper objectMapper;
    private final RestClient restClient;

    @PostMapping("/login")
    public String loginProcess(@RequestParam String email,
                               @RequestParam String password,
                               HttpServletResponse response) {

        String authUrl = "http://220.67.216.11:8080/login";
        Map<String, String> requestBody = Map.of("username", email, "password", password);

        try {
            String responseBody = restClient.post()
                    .uri(authUrl)
                    .body(requestBody)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (req, res) -> {
                        throw new HttpClientErrorException(res.getStatusCode());
                    })
                    .body(String.class);

            AuthResponse authData =
                    objectMapper.readValue(responseBody, AuthResponse.class);

            ResponseCookie cookie = ResponseCookie.from("access_token", authData.getAccessToken())
                    .httpOnly(true)
                    .path("/")
                    .maxAge(86400)
                    .secure(false)
                    .sameSite("Lax")
                    .build();

            response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
            return "redirect:/";

        } catch (HttpClientErrorException e) {
            log.warn("로그인 실패: status={}", e.getStatusCode());
            return "redirect:/login?error";

        } catch (Exception e) {
            log.error("인증 서버 통신 중 오류 발생", e);
            return "redirect:/login?error";
        }
    }
}