package com.cems.service;

import com.cems.dto.StudentDTO;
import com.cems.model.Student;
import com.cems.model.Faculty;
import com.cems.model.Department;
import com.cems.repository.StudentRepository;
import com.cems.repository.FacultyRepository;
import com.cems.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private FacultyRepository facultyRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Page<StudentDTO> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(this::convertToDTO);
    }
    
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return convertToDTO(student);
    }
    
    public StudentDTO createStudent(StudentDTO dto) {
        Faculty faculty = facultyRepository.findById(dto.getFacultyId())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        
        Student student = new Student();
        student.setMatricNumber(dto.getMatricNumber());
        student.setFullName(dto.getFullName());
        student.setEmail(dto.getEmail());
        student.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        student.setFaculty(faculty);
        student.setDepartment(department);
        student.setClassAttendance(dto.getClassAttendance());
        student.setContinuousAssessmentScore(dto.getContinuousAssessmentScore());
        student.setStatus("ACTIVE");
        
        Student saved = studentRepository.save(student);
        return convertToDTO(saved);
    }
    
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        student.setFullName(dto.getFullName());
        student.setEmail(dto.getEmail());
        student.setClassAttendance(dto.getClassAttendance());
        student.setContinuousAssessmentScore(dto.getContinuousAssessmentScore());
        
        if (dto.getFacultyId() != null) {
            Faculty faculty = facultyRepository.findById(dto.getFacultyId())
                    .orElseThrow(() -> new RuntimeException("Faculty not found"));
            student.setFaculty(faculty);
        }
        
        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            student.setDepartment(department);
        }
        
        Student saved = studentRepository.save(student);
        return convertToDTO(saved);
    }
    
    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setMatricNumber(student.getMatricNumber());
        dto.setFullName(student.getFullName());
        dto.setEmail(student.getEmail());
        dto.setFacultyId(student.getFaculty().getId());
        dto.setFacultyName(student.getFaculty().getName());
        dto.setDepartmentId(student.getDepartment().getId());
        dto.setDepartmentName(student.getDepartment().getName());
        dto.setClassAttendance(student.getClassAttendance());
        dto.setContinuousAssessmentScore(student.getContinuousAssessmentScore());
        dto.setStatus(student.getStatus());
        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());
        return dto;
    }
}
