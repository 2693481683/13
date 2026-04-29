package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 盘点差异类型枚举
 */
public enum InventoryDifferenceType {

    OVER(1, "盘盈", "success"),
    SHORT(2, "盘亏", "danger"),
    NORMAL(3, "正常", "secondary");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, InventoryDifferenceType> CODE_MAP = new HashMap<>();

    static {
        for (InventoryDifferenceType type : InventoryDifferenceType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    InventoryDifferenceType(int code, String description, String style) {
        this.code = code;
        this.description = description;
        this.style = style;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getStyle() {
        return style;
    }

    public static InventoryDifferenceType fromCode(int code) {
        return CODE_MAP.getOrDefault(code, NORMAL);
    }

    public static String getDescription(int code) {
        InventoryDifferenceType type = fromCode(code);
        return type.getDescription();
    }

    public static String getStyle(int code) {
        InventoryDifferenceType type = fromCode(code);
        return type.getStyle();
    }
}
