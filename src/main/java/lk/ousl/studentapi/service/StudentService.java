
package lk.ousl.studentapi.service;

import lk.ousl.studentapi.dto.StudentDTO;
import lk.ousl.studentapi.entity.Student;
import lk.ousl.studentapi.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private StudentDTO convertToDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public Optional<StudentDTO> getStudentById(Long id) {
        return studentRepository.findById(id)
                .map(this::convertToDTO);
    }

    public StudentDTO createStudent(StudentDTO studentDTO) {

        Student student = new Student(
                studentDTO.getName(),
                studentDTO.getEmail(),
                studentDTO.getCourse()
        );

        Student savedStudent = studentRepository.save(student);

        return convertToDTO(savedStudent);
    }

    public Optional<StudentDTO> updateStudent(
            Long id, StudentDTO studentDTO) {

        return studentRepository.findById(id).map(student -> {

            student.setName(studentDTO.getName());
            student.setEmail(studentDTO.getEmail());
            student.setCourse(studentDTO.getCourse());

            Student updatedStudent = studentRepository.save(student);

            return convertToDTO(updatedStudent);
        });
    }

    public boolean deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);

        return true;
    }
}

