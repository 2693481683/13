package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 盘点状态枚举
 */
public enum InventoryCheckStatus {

    IN_PROGRESS(0, "进行中", "info"),
    COMPLETED(1, "已完成", "success");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, InventoryCheckStatus> CODE_MAP = new HashMap<>();

    static {
        for (InventoryCheckStatus status : InventoryCheckStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    InventoryCheckStatus(int code, String description, String style) {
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

    public static InventoryCheckStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, IN_PROGRESS);
    }

    public static String getDescription(int code) {
        InventoryCheckStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        InventoryCheckStatus status = fromCode(code);
        return status.getStyle();
    }
}
