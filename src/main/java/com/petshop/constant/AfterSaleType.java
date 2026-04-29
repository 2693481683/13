package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 售后类型枚举
 */
public enum AfterSaleType {

    RETURN(1, "退货"),
    EXCHANGE(2, "换货"),
    REFUND(3, "退款");

    private final int code;
    private final String description;

    private static final Map<Integer, AfterSaleType> CODE_MAP = new HashMap<>();

    static {
        for (AfterSaleType type : AfterSaleType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    AfterSaleType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static AfterSaleType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        AfterSaleType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }
}
