package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 审批状态枚举
 */
public enum ApprovalStatus {

    PENDING(0, "待审批", "info"),
    IN_PROGRESS(1, "审批中", "primary"),
    APPROVED(2, "审批通过", "success"),
    REJECTED(3, "审批不通过", "danger");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, ApprovalStatus> CODE_MAP = new HashMap<>();

    static {
        for (ApprovalStatus status : ApprovalStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    ApprovalStatus(int code, String description, String style) {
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

    public static ApprovalStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING);
    }

    public static String getDescription(int code) {
        ApprovalStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        ApprovalStatus status = fromCode(code);
        return status.getStyle();
    }

    public boolean isPending() {
        return this == PENDING || this == IN_PROGRESS;
    }

    public boolean isCompleted() {
        return this == APPROVED || this == REJECTED;
    }
}
