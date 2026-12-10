
package lk.ousl.studentapi.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentDTOTest {

    // Test 1: Default constructor
    @Test
    void defaultConstructor_shouldInitializeEmptyFields() {

        StudentDTO dto = new StudentDTO();

        assertNull(dto.getId());
        assertNull(dto.getName());
        assertNull(dto.getEmail());
        assertNull(dto.getCourse());
    }

    // Test 2: Parameterized constructor
    @Test
    void parameterizedConstructor_shouldSetAllFields() {

        StudentDTO dto = new StudentDTO(
                1L,
                "Ravindu",
                "ravindu@example.com",
                "Computer Science"
        );

        assertEquals(1L, dto.getId());
        assertEquals("Ravindu", dto.getName());
        assertEquals("ravindu@example.com", dto.getEmail());
        assertEquals("Computer Science", dto.getCourse());
    }

    // Test 3: Setters and Getters
    @Test
    void settersAndGetters_shouldWorkCorrectly() {

        StudentDTO dto = new StudentDTO();

        dto.setId(2L);
        dto.setName("Nimal");
        dto.setEmail("nimal@example.com");
        dto.setCourse("Information Technology");

        assertEquals(2L, dto.getId());
        assertEquals("Nimal", dto.getName());
        assertEquals("nimal@example.com", dto.getEmail());
        assertEquals("Information Technology", dto.getCourse());
    }
}
