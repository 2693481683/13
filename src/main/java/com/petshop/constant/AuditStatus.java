package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 审核状态枚举
 */
public enum AuditStatus {

    PENDING(0, "待审核", "info"),
    APPROVED(1, "审核通过", "success"),
    REJECTED(2, "审核不通过", "danger");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, AuditStatus> CODE_MAP = new HashMap<>();

    static {
        for (AuditStatus status : AuditStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    AuditStatus(int code, String description, String style) {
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

    public static AuditStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING);
    }

    public static String getDescription(int code) {
        AuditStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        AuditStatus status = fromCode(code);
        return status.getStyle();
    }

    public boolean isPending() {
        return this == PENDING;
    }

    public boolean isProcessed() {
        return this == APPROVED || this == REJECTED;
    }
}
