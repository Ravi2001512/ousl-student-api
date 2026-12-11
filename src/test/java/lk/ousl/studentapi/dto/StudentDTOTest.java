
package lk.ousl.studentapi.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentDTOTest {

    @Test
    void constructor_shouldInitializeAllFields() {

        StudentDTO dto = new StudentDTO(
                1L,
                "Ravindu",
                "ravindu@example.com",
                "Computer Science"
        );

        assertEquals(1L, dto.id());
        assertEquals("Ravindu", dto.name());
        assertEquals("ravindu@example.com", dto.email());
        assertEquals("Computer Science", dto.course());
    }

    @Test
    void recordsWithSameValues_shouldBeEqual() {

        StudentDTO first = new StudentDTO(
                1L, "Ravindu",
                "ravindu@example.com",
                "Computer Science"
        );

        StudentDTO second = new StudentDTO(
                1L, "Ravindu",
                "ravindu@example.com",
                "Computer Science"
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void toString_shouldContainStudentDetails() {

        StudentDTO dto = new StudentDTO(
                1L,
                "Ravindu",
                "ravindu@example.com",
                "Computer Science"
        );

        assertTrue(dto.toString().contains("Ravindu"));
        assertTrue(dto.toString().contains("Computer Science"));
    }
}
