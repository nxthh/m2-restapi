package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // LOGIC HERE

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    //    create user
    UserResponse create(UserCreateRequest userCreateRequest);

    //    update existing user by ID
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) ;

    //    delete existing user by ID
    void deleteById(UUID id);
}
