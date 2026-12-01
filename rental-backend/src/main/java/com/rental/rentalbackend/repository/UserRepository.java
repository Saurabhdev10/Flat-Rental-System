package com.rental.rentalbackend.repository;

import com.rental.rentalbackend.entity.User;
import com.rental.rentalbackend.enums.AccountStatus;
import com.rental.rentalbackend.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    List<User> findByAccountStatus(AccountStatus accountStatus);

    List<User> findByRoleAndAccountStatus(Role role, AccountStatus accountStatus);

}
