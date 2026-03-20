package ru.mrrybkin.mapper;

import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.mrrybkin.dto.SprintDto;
import ru.mrrybkin.entity.Sprint;

/** Маппер для {@link Sprint} */
@Mapper(componentModel = "spring")
public abstract class SprintMapper {

    @IterableMapping(qualifiedByName = "toDto")
    public abstract List<SprintDto> toSprintDtoList(List<Sprint> sprints);

    @Mapping(target = "tgId", ignore = true)
    @Named("toDto")
    public abstract SprintDto toSprintDto(Sprint sprint);

    public abstract Sprint toSprint(SprintDto sprintDto);
}
