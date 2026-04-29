package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 质检周期枚举
 */
public enum InspectionCycle {

    MONTHLY(1, "每月"),
    QUARTERLY(2, "每季度"),
    HALF_YEARLY(3, "每半年"),
    YEARLY(4, "每年");

    private final int code;
    private final String description;

    private static final Map<Integer, InspectionCycle> CODE_MAP = new HashMap<>();

    static {
        for (InspectionCycle cycle : InspectionCycle.values()) {
            CODE_MAP.put(cycle.code, cycle);
        }
    }

    InspectionCycle(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static InspectionCycle fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        InspectionCycle cycle = fromCode(code);
        return cycle != null ? cycle.getDescription() : "未知";
    }
}
