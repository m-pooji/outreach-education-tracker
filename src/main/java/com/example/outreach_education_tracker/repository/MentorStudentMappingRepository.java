package com.example.outreach_education_tracker.repository;

import com.example.outreach_education_tracker.entity.MentorStudentMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MentorStudentMappingRepository extends JpaRepository<MentorStudentMapping, Integer> {

    /**
     * Finds all mappings for a specific mentor.
     * Spring Data JPA automatically creates the query based on the method name.
     * It looks for a 'mentor' field in MentorStudentMapping, and a 'userId' field in User.
     */
    List<MentorStudentMapping> findByMentor_UserId(Integer mentorId);
}
