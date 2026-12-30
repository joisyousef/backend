
package com.youssef.backend.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/dummy/users")
public class UserController {

    // ==========================================
    // PATH VARIABLES
    // ==========================================

    @GetMapping({"/{userId}/posts/{postId}", "/{userId}"})
    public String searchUserPostWithMultiPathVariables(
            @PathVariable Long userId,
            @PathVariable Long postId) {

        String response;

        if (postId == null) {
            response = "Fetched user with id: " + userId;
        } else {
            response = "Fetched user with id: " + userId
                    + " and post id: " + postId;
        }

        return response;
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public String searchUserOrderWithMultiPathVariables(
            @PathVariable(name = "userId") Long customerId,
            @PathVariable Long orderId) {

        return "Fetched user with id: " + customerId
                + " and order id: " + orderId;
    }

    @GetMapping("/{userId}/address/{addressId}")
    public String searchUserAddressWithMultiPathVariables(
            @PathVariable Map<String, String> pathVariableMap) {

        return "Fetched user with id: " + pathVariableMap.get("userId")
                + " and address id: " + pathVariableMap.get("addressId");
    }


    // ==========================================
    // QUERY PARAMETERS
    // ==========================================

    @GetMapping("/search")
    public String searchUserWithQueryParams(
            @RequestParam(required = false, defaultValue = "Guest") String name,
            @RequestParam(name = "gender") String sex) {

        return "Fetched user with query params: " + name
                + " and gender: " + sex;
    }

    @GetMapping("/search/map")
    public String searchUserWithMapQueryParams(
            @RequestParam Map<String, String> pathVariableMap) {

        return "Fetched user with query params: "
                + pathVariableMap.get("name")
                + " and gender: " + pathVariableMap.get("gender");
    }


    // ==========================================
    // REQUEST HEADERS
    // ==========================================

    @GetMapping("/headers")
    public String readRequestHeaders(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(
                    name = "User-Location",
                    required = false,
                    defaultValue = "Egypt"
            ) String userLocation) {

        return "Received: " + userAgent + " " + userLocation;
    }

    @GetMapping("/headers/map")
    public String readRequestHeadersWithMap(
            @RequestHeader Map<String, String> requestHeadersMap) {

        return "Received: "
                + requestHeadersMap.get("User-Agent")
                + " "
                + requestHeadersMap.get("User-Location");
    }

    @GetMapping("/headers/map/http-headers")
    public String readRequestHeadersWithHttpHeaders(
            @RequestHeader HttpHeaders requestHeaders) {

        return "Received: "
                + requestHeaders.get("User-Agent")
                + " "
                + requestHeaders.get("User-Location");
    }

}
