package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // LOGIC HERE

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

//    User create(User user);
    UserResponse create(UserCreateRequest userCreateRequest);

//    void deleteById(UUID id);
}
