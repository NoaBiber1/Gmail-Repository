package com.advancedprog.memail.model.entity;

public class LabelMenuItem {
    public static final int TYPE_FIXED_FOLDER = 0;
    public static final int TYPE_USER_LABEL = 1;

    private final int type;
    private final String name;
    private Label label;


    public LabelMenuItem(String name) {
        this.type = TYPE_FIXED_FOLDER;
        this.name = name;
    }

    public LabelMenuItem(Label label) {
        this.type = TYPE_USER_LABEL;
        this.label = label;
        this.name = label.getName();
    }

    public int getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Label getLabel() {
        return label;
    }
}