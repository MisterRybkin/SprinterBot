package ru.mrrybkin.dto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.*;
import org.apache.commons.lang3.StringUtils;
import ru.mrrybkin.entity.Sprint;

/** Dto для {@link Sprint} */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SprintDto {
    /** Id спринта */
    private Long id;

    /** Дата начала спринта */
    private LocalDate startDate;

    /** Дата окончания спринта */
    private LocalDate endDate;

    /** id аккаунта tg */
    private Long tgId;

    /** Цели спринта */
    @Builder.Default private List<SprintGoalDto> sprintGoals = new LinkedList<>();

    @Override
    public String toString() {
        var formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        if (sprintGoals == null) sprintGoals = new LinkedList<>();
        var listStr =
                IntStream.range(0, sprintGoals.size())
                        .mapToObj(i -> (i + 1) + ". " + sprintGoals.get(i).toString())
                        .collect(Collectors.joining("\n "));
        return String.format(
                "Дата начала спринта - %s\nДата окончания спринта - %s\nЦели спринта:\n %s",
                startDate != null ? startDate.format(formatter) : StringUtils.EMPTY,
                endDate != null ? endDate.format(formatter) : StringUtils.EMPTY,
                listStr);
    }
}
