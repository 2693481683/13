package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 审核类型枚举
 */
public enum AuditType {

    PRODUCT_ON_SHELF(1, "上架审核"),
    PRODUCT_OFF_SHELF(2, "下架审核"),
    QUOTA_EXCEED(3, "额度超限审批"),
    AFTER_SALE(4, "售后处理审批");

    private final int code;
    private final String description;

    private static final Map<Integer, AuditType> CODE_MAP = new HashMap<>();

    static {
        for (AuditType type : AuditType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    AuditType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static AuditType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        AuditType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }
}
