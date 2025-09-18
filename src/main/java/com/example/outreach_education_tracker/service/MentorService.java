package com.example.outreach_education_tracker.service;

import com.example.outreach_education_tracker.dto.UserDto; // You will create this DTO
import com.example.outreach_education_tracker.entity.MentorStudentMapping;
import com.example.outreach_education_tracker.entity.User;
import com.example.outreach_education_tracker.repository.MentorStudentMappingRepository;
import com.example.outreach_education_tracker.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MentorService {

    @Autowired
    private MentorStudentMappingRepository mappingRepository;

    @Autowired
    private UserRepository userRepository;

     public MentorStudentMapping assignMentorToStudent(Integer mentorId, Integer studentId) {
        User mentor = userRepository.findById(mentorId)
                .filter(user -> user.getRole() == com.example.outreach_education_tracker.entity.Role.MENTOR)
                .orElseThrow(() -> new EntityNotFoundException("Mentor not found with ID: " + mentorId));

        User student = userRepository.findById(studentId)
                .filter(user -> user.getRole() == com.example.outreach_education_tracker.entity.Role.STUDENT)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with ID: " + studentId));

        MentorStudentMapping newMapping = new MentorStudentMapping();
        newMapping.setMentor(mentor);
        newMapping.setStudent(student);

        return mappingRepository.save(newMapping);
    }

    public List<UserDto> getAssignedStudents(Integer mentorId) {
        // 1. First, check if a user with this ID actually exists and is a mentor
        userRepository.findById(mentorId)
                .filter(user -> user.getRole() == com.example.outreach_education_tracker.entity.Role.MENTOR)
                .orElseThrow(() -> new EntityNotFoundException("Mentor not found with ID: " + mentorId));

        // 2. Find all the mapping objects for this mentor
        List<MentorStudentMapping> mappings = mappingRepository.findByMentor_UserId(mentorId);

        // 3. Extract the student from each mapping and convert it to a DTO
        return mappings.stream()
                .map(MentorStudentMapping::getStudent) // From each mapping, get the User object (the student)
                .map(this::convertToUserDto)         // Convert each User object to a UserDto
                .collect(Collectors.toList());
    }

    // Helper method to convert a User Entity to a User DTO
    private UserDto convertToUserDto(User user) {
        UserDto dto = new UserDto();
        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }
}