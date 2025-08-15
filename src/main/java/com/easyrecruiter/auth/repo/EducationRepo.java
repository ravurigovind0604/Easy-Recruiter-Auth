package com.easyrecruiter.auth.repo;

import com.easyrecruiter.auth.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EducationRepo extends JpaRepository<Education, Long> {
    // Additional query methods can be defined here if needed
}
