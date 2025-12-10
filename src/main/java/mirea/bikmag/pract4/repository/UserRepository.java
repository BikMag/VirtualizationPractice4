package mirea.bikmag.pract4.repository;

import mirea.bikmag.pract4.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
}