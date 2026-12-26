package roomescape.dto;

import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalTime;
import roomescape.domain.Time;

@GroupSequence({TimeRequest.class, TimeRequest.PatternCheck.class})
public record TimeRequest(
        @NotBlank(message = "시간을 입력해야 합니다.")
        @Pattern(regexp = "\\d{2}:\\d{2}", message = "시간은 HH:mm 형식이어야 합니다.", groups = PatternCheck.class)
        String time) {

    interface PatternCheck {
    }

    public Time toEntity() {
        return new Time(LocalTime.parse(time));
    }
}
