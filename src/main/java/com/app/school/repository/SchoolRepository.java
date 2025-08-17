package com.app.school.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.school.model.School;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
}