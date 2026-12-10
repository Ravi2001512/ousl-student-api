
package lk.ousl.studentapi.controller;

import lk.ousl.studentapi.dto.StudentDTO;
import lk.ousl.studentapi.service.StudentService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    // Test 1: Get all students
    @Test
    void getAllStudents_shouldReturnStudentList() {

        StudentDTO student = mock(StudentDTO.class);
        List<StudentDTO> students = List.of(student);

        when(studentService.getAllStudents()).thenReturn(students);

        List<StudentDTO> result = studentController.getAllStudents();

        assertEquals(1, result.size());
        assertSame(student, result.get(0));

        verify(studentService).getAllStudents();
    }

    // Test 2: Get student by ID - Found
    @Test
    void getStudentById_shouldReturnStudent() {

        StudentDTO student = mock(StudentDTO.class);

        when(studentService.getStudentById(1L))
                .thenReturn(Optional.of(student));

        ResponseEntity<StudentDTO> response =
                studentController.getStudentById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(student, response.getBody());
    }

    // Test 3: Get student by ID - Not Found
    @Test
    void getStudentById_shouldReturnNotFound() {

        when(studentService.getStudentById(99L))
                .thenReturn(Optional.empty());

        ResponseEntity<StudentDTO> response =
                studentController.getStudentById(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    // Test 4: Create student
    @Test
    void createStudent_shouldReturnCreated() {

        StudentDTO input = mock(StudentDTO.class);
        StudentDTO saved = mock(StudentDTO.class);

        when(studentService.createStudent(input)).thenReturn(saved);

        ResponseEntity<StudentDTO> response =
                studentController.createStudent(input);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(saved, response.getBody());
    }

    // Test 5: Update student - Found
    @Test
    void updateStudent_shouldReturnUpdatedStudent() {

        StudentDTO input = mock(StudentDTO.class);
        StudentDTO updated = mock(StudentDTO.class);

        when(studentService.updateStudent(1L, input))
                .thenReturn(Optional.of(updated));

        ResponseEntity<StudentDTO> response =
                studentController.updateStudent(1L, input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(updated, response.getBody());
    }

    // Test 6: Update student - Not Found
    @Test
    void updateStudent_shouldReturnNotFound() {

        StudentDTO input = mock(StudentDTO.class);

        when(studentService.updateStudent(99L, input))
                .thenReturn(Optional.empty());

        ResponseEntity<StudentDTO> response =
                studentController.updateStudent(99L, input);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    // Test 7: Delete student - Success
    @Test
    void deleteStudent_shouldReturnNoContent() {

        when(studentService.deleteStudent(1L)).thenReturn(true);

        ResponseEntity<Void> response =
                studentController.deleteStudent(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
    }

    // Test 8: Delete student - Not Found
    @Test
    void deleteStudent_shouldReturnNotFound() {

        when(studentService.deleteStudent(99L)).thenReturn(false);

        ResponseEntity<Void> response =
                studentController.deleteStudent(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
