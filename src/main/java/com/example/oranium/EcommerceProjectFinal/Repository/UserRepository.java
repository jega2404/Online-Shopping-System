package com.example.oranium.EcommerceProjectFinal.Repository;

import com.example.oranium.EcommerceProjectFinal.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // ❌ Not recommended: plain-text lookup
    // User findByEmailAndPassword(String email, String password);

    // ✅ Correct way (used by Spring Security)
    Optional<User> findByUserName(String userName);

    // ✅ Extra if you want to fetch by role
    List<User> findByRole(String role);
}
