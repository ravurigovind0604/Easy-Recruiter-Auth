package com.easyrecruiter.auth.repo;

import com.easyrecruiter.auth.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepo extends JpaRepository<Profile, Long> {
    // Additional query methods can be defined here if needed
}
