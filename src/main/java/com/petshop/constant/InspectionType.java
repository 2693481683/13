package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 质检类型枚举
 */
public enum InspectionType {

    WAREHOUSE_IN(1, "入库质检"),
    REGULAR(2, "定期质检"),
    AFTER_SALE(3, "售后质检");

    private final int code;
    private final String description;

    private static final Map<Integer, InspectionType> CODE_MAP = new HashMap<>();

    static {
        for (InspectionType type : InspectionType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    InspectionType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static InspectionType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        InspectionType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }
}
