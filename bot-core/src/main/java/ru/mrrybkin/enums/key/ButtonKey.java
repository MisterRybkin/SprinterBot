package ru.mrrybkin.enums.key;

/** Ключи от текстовок для кнопок */
public enum ButtonKey implements TextKey {
    START_CREATE_SPRINT("button.start.create.sprint"),
    START_SHOW_ACTIVE_SPRINT("button.start.show.active.sprint"),
    START_SHOW_ALL_SPRINT("button.start.show.all.sprint"),

    CHANGE_SPRINT_BUTTON("button.change.sprint"),

    CREATE_GOAL_SPRINT_BUTTON("button.create.goal.sprint.button"),
    CHANGE_GOAL_SPRINT("button.change.goal.sprint"),
    CHANGE_DATE_SPRINT("button.change.date.sprint"),
    DELETE_GOAL_SPRINT("button.delete.goal.sprint"),

    DELETE_SPRINT("button.delete.sprint"),

    SAVE_AND_EXIT("button.save.and.exit"),
    RETURN_IN_MAIN("button.return.in.main"),
    RETURN("button.return");

    private final String key;

    ButtonKey(String key) {
        this.key = key;
    }

    @Override
    public String key() {
        return key;
    }
}
