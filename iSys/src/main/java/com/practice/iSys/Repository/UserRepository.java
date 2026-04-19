package com.practice.iSys.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.practice.iSys.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
