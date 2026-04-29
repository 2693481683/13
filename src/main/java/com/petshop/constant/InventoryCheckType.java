package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 盘点类型枚举
 */
public enum InventoryCheckType {

    FULL(1, "全盘"),
    PARTIAL(2, "抽盘");

    private final int code;
    private final String description;

    private static final Map<Integer, InventoryCheckType> CODE_MAP = new HashMap<>();

    static {
        for (InventoryCheckType type : InventoryCheckType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    InventoryCheckType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static InventoryCheckType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        InventoryCheckType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }
}
