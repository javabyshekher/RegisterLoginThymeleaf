package in.ashokit.app.repository;

import in.ashokit.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM USERS_TABLE WHERE USERNAME = ?)", nativeQuery = true)
    Long existsByUsername(String username);

    User findByEmail(String email);
}
