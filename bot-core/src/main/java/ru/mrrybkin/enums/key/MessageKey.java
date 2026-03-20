package ru.mrrybkin.enums.key;

/** Ключи от сообщений для пользователя */
public enum MessageKey implements TextKey {
    START_MESSAGE("start.main"),
    CREATE_SPRINT("create.sprint"),
    CHANGE_SPRINT("change.sprint"),
    SPRINT_DATE_START("sprint.date.start"),
    SPRINT_DATE_END("sprint.date.end"),
    SPRINT_SAVED("create.sprint.saved"),

    CREATE_GOAL_SPRINT("create.goal.sprint"),
    CREATE_GOAL_SPRINT_TEXT("create.goal.sprint.text"),
    CREATE_GOAL_SPRINT_NEW_UNIT("create.goal.sprint.new.unit"),
    CREATE_GOAL_SPRINT_NUMBER_POINTS_ALL("create.goal.sprint.number.points.all"),
    CREATE_GOAL_SPRINT_NUMBER_POINTS_COMPLETED("create.goal.sprint.number.points.completed"),
    CREATE_GOAL_SPRINT_FINISH("create.goal.sprint.finish"),

    CHANGE_GOAL_SPRINT_START("change.goal.sprint.start"),
    CHANGE_GOAL_SPRINT_FINISH("change.goal.sprint.finish"),

    NO_GOALS("no.goals"),

    DELETE_GOAL_SPRINT_START("delete.goal.sprint.start"),
    ;

    private final String key;

    MessageKey(String key) {
        this.key = key;
    }

    @Override
    public String key() {
        return key;
    }
}
