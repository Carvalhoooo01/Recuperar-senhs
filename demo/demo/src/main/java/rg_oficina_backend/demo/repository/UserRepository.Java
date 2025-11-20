package rg_oficina_backend.repository;

import rg_oficina_backend.demo.model.User;  // ✅ CORRETO!
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository  // ← ADICIONE esta anotação também
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}