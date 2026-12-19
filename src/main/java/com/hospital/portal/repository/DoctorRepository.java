package com.hospital.portal.repository;

import com.hospital.portal.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
 List<Doctor> findBySpecializationIgnoreCase(String specialization);
}
