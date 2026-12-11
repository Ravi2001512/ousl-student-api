
package lk.ousl.studentapi.dto;

public record StudentDTO(
        Long id,
        String name,
        String email,
        String course
) {
}
