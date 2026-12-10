package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

//    Native SQL Query
    @Query(
            value = """
            SELECT EXISTS(
                SELECT u.id, u.username
                FROM User AS u
                WHERE u.username = ?1
            )
            """,
            nativeQuery = false
    )
    Boolean checkUsername(String username);

    Boolean existsByUsername(String username);

//    Expected result -> Single -> Optional<SingleObject>
    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

//    Expected result
    List<User> findByIsActive(Boolean isActive);
}