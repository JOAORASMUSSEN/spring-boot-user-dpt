package com.joaorasmussen.userdpt.repositories;

import com.joaorasmussen.userdpt.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
