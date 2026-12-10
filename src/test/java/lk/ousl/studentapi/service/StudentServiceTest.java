
package lk.ousl.studentapi.service;

import lk.ousl.studentapi.dto.StudentDTO;
import lk.ousl.studentapi.entity.Student;
import lk.ousl.studentapi.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void getAllStudentsTest() {

        Student student = new Student(
                "Nimal Perera",
                "nimal@gmail.com",
                "IT"
        );
        student.setId(1L);

        when(studentRepository.findAll())
                .thenReturn(List.of(student));

        List<StudentDTO> result =
                studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Nimal Perera", result.get(0).getName());
        assertEquals("nimal@gmail.com", result.get(0).getEmail());
    }

    @Test
    void getStudentByIdTest() {

        Student student = new Student(
                "Nimal Perera",
                "nimal@gmail.com",
                "IT"
        );
        student.setId(1L);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Optional<StudentDTO> result =
                studentService.getStudentById(1L);

        assertTrue(result.isPresent());
        assertEquals("Nimal Perera", result.get().getName());
    }

    @Test
    void getStudentByIdNotFoundTest() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<StudentDTO> result =
                studentService.getStudentById(99L);

        assertTrue(result.isEmpty());
    }

    @Test
    void createStudentTest() {

        StudentDTO dto = new StudentDTO(
                null,
                "Kamal Silva",
                "kamal@gmail.com",
                "IT"
        );

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> {
                    Student student = invocation.getArgument(0);
                    student.setId(2L);
                    return student;
                });

        StudentDTO result =
                studentService.createStudent(dto);

        assertEquals(2L, result.getId());
        assertEquals("Kamal Silva", result.getName());
        assertEquals("IT", result.getCourse());
    }

    @Test
    void updateStudentTest() {

        Student existing = new Student(
                "Old Name",
                "old@gmail.com",
                "IT"
        );
        existing.setId(1L);

        StudentDTO updated = new StudentDTO(
                null,
                "New Name",
                "new@gmail.com",
                "Software Engineering"
        );

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Optional<StudentDTO> result =
                studentService.updateStudent(1L, updated);

        assertTrue(result.isPresent());
        assertEquals("New Name", result.get().getName());
        assertEquals("new@gmail.com", result.get().getEmail());
        assertEquals("Software Engineering", result.get().getCourse());
    }

    @Test
    void updateStudentNotFoundTest() {

        when(studentRepository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<StudentDTO> result =
                studentService.updateStudent(
                        99L,
                        new StudentDTO(null, "Test", "test@gmail.com", "IT")
                );

        assertTrue(result.isEmpty());

        verify(studentRepository, never()).save(any(Student.class));
    }

    @Test
    void deleteStudentTest() {

        when(studentRepository.existsById(1L))
                .thenReturn(true);

        boolean result = studentService.deleteStudent(1L);

        assertTrue(result);
        verify(studentRepository).deleteById(1L);
    }

    @Test
    void deleteStudentNotFoundTest() {

        when(studentRepository.existsById(99L))
                .thenReturn(false);

        boolean result = studentService.deleteStudent(99L);

        assertFalse(result);

        verify(studentRepository, never()).deleteById(99L);
    }
}
