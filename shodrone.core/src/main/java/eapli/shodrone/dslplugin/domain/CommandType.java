package eapli.shodrone.dslplugin.domain;

import org.aspectj.apache.bcel.classfile.Unknown;

public enum CommandType {
    MOVE("move"),
    ROTATE("rotate"),
    LIGHTS_ON("lightsOn"),
    LIGHTS_OFF("lightsOff"),
    PAUSE("pause"),
    MOVE_POS("movePos"),
    BEFORE_BLOCK("before"),
    GROUP_BLOCK("group"),
    UNKNOWN("UNKNOWN"),
    AFTER_BLOCK("after");


    private final String dslName;

    CommandType(String dslName) {
        this.dslName = dslName;
    }

    public String getDslName() {
        return dslName;
    }

    public static CommandType fromDslName(String dslName) {
        for (CommandType type : values()) {
            if (type.dslName.equals(dslName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown command type: " + dslName);
    }
}