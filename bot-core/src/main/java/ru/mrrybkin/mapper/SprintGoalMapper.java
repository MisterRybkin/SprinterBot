package ru.mrrybkin.mapper;

import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.mrrybkin.dto.SprintGoalDto;
import ru.mrrybkin.entity.Sprint;
import ru.mrrybkin.entity.SprintGoal;

/** Маппер для {@link SprintGoal} */
@Mapper(componentModel = "spring")
public abstract class SprintGoalMapper {

    @IterableMapping(qualifiedByName = "toEntity")
    public abstract List<SprintGoal> toListEntity(List<SprintGoalDto> sprintGoalDtos);

    @IterableMapping(qualifiedByName = "toDto")
    public abstract List<SprintGoalDto> toListDtoEntity(List<SprintGoal> sprintGoals);

    @Mapping(target = "sprintId", source = "sprint.id")
    @Named("toDto")
    public abstract SprintGoalDto toDto(SprintGoal sprintGoal);

    @Mapping(target = "sprint", source = "sprintId")
    @Named("toEntity")
    public abstract SprintGoal toEntity(SprintGoalDto sprintGoalDto);

    protected Sprint mapSprintIdToSprint(Long sprintId) {
        if (sprintId == null) {
            return null;
        }
        Sprint sprint = new Sprint();
        sprint.setId(sprintId);
        return sprint;
    }

    protected Long mapSprintToSprintId(Sprint sprint) {
        return sprint != null ? sprint.getId() : null;
    }
}
