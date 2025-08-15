package com.easyrecruiter.auth.repo;

import com.easyrecruiter.auth.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExperienceRepo extends JpaRepository<Experience, Long> {
    // Additional query methods can be defined here if needed
}
