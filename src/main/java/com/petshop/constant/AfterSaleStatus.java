package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 售后状态枚举
 */
public enum AfterSaleStatus {

    PENDING(0, "待处理", "warning"),
    IN_PROGRESS(1, "处理中", "info"),
    COMPLETED(2, "已完成", "success"),
    REJECTED(3, "已拒绝", "danger");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, AfterSaleStatus> CODE_MAP = new HashMap<>();

    static {
        for (AfterSaleStatus status : AfterSaleStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    AfterSaleStatus(int code, String description, String style) {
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

    public static AfterSaleStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING);
    }

    public static String getDescription(int code) {
        AfterSaleStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        AfterSaleStatus status = fromCode(code);
        return status.getStyle();
    }

    public boolean isPending() {
        return this == PENDING || this == IN_PROGRESS;
    }

    public boolean isCompleted() {
        return this == COMPLETED || this == REJECTED;
    }
}
