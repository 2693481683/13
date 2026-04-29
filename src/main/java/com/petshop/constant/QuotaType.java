package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 商家额度类型枚举
 */
public enum QuotaType {

    YEARLY(1, "年度额度"),
    MONTHLY(2, "月度额度");

    private final int code;
    private final String description;

    private static final Map<Integer, QuotaType> CODE_MAP = new HashMap<>();

    static {
        for (QuotaType type : QuotaType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    QuotaType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static QuotaType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        QuotaType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }
}
