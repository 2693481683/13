package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 质检状态枚举
 */
public enum QualityStatus {

    QUALIFIED(1, "合格", "success"),
    UNQUALIFIED(2, "不合格", "danger"),
    PENDING_RECHECK(3, "待复检", "warning");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, QualityStatus> CODE_MAP = new HashMap<>();

    static {
        for (QualityStatus status : QualityStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    QualityStatus(int code, String description, String style) {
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

    public static QualityStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING_RECHECK);
    }

    public static String getDescription(int code) {
        QualityStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        QualityStatus status = fromCode(code);
        return status.getStyle();
    }
}
