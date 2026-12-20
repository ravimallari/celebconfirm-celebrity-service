package com.celebconfirm.celebrityservice.clients;

import com.celebconfirm.celebrityservice.dtos.DummyJsonUserDto;
import com.celebconfirm.celebrityservice.dtos.DummyJsonUserListDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class DummyJsonClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public DummyJsonClient(RestTemplate restTemplate, @Value("${dummyjson.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<DummyJsonUserDto> getUsers(int limit) {
        DummyJsonUserListDto response =
                restTemplate.getForObject(baseUrl + "/users?limit={limit}", DummyJsonUserListDto.class, limit);
        return response == null ? List.of() : response.getUsers();
    }

    public DummyJsonUserDto getUser(Long id) {
        try {
            return restTemplate.getForObject(baseUrl + "/users/{id}", DummyJsonUserDto.class, id);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public DummyJsonUserDto addUser(DummyJsonUserDto user) {
        return restTemplate.postForObject(baseUrl + "/users/add", user, DummyJsonUserDto.class);
    }

    public DummyJsonUserDto updateUser(Long id, DummyJsonUserDto user) {
        try {
            return restTemplate.exchange(baseUrl + "/users/{id}", HttpMethod.PUT, new HttpEntity<>(user),
                    DummyJsonUserDto.class, id).getBody();
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public boolean deleteUser(Long id) {
        try {
            HttpStatusCode status = restTemplate.exchange(baseUrl + "/users/{id}", HttpMethod.DELETE, null,
                    Void.class, id).getStatusCode();
            return status.is2xxSuccessful();
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }
}
