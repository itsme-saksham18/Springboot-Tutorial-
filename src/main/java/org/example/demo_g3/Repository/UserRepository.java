package org.example.demo_g3.Repository;

import org.example.demo_g3.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Double> {

}
