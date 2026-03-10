package com.ajaramillo.systemdomain.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.ajaramillo.systemdomain.business.model.User;

@Repository
@Transactional
public interface UserRepository extends JpaRepository<User, Long> {

}
