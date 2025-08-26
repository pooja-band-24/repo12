package com.guvi.hospitalManagement.Repository;

import com.guvi.hospitalManagement.Entity.Doctor;
import com.guvi.hospitalManagement.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository  extends JpaRepository<Role,Integer> {
    Role findByName(String user);

    Optional<Role> findByUser_Id(Integer userId);
}
