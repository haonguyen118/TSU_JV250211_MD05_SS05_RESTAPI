package ra.tsu_jv250211_md05_ss05.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class GradeDto {
    private Long studentId;
    private Long courseId;
    private Double score;
}
