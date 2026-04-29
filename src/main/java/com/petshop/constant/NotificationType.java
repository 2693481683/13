package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 通知类型枚举
 */
public enum NotificationType {

    STOCK_WARNING(1, "库存预警", "danger"),
    ORDER_SHIP(2, "订单发货", "info"),
    AFTER_SALE(3, "售后待处理", "warning"),
    APPROVAL(4, "审批待办", "primary"),
    ACTIVITY(5, "活动审核", "success");

    private final int code;
    private final String description;
    private final String iconStyle;

    private static final Map<Integer, NotificationType> CODE_MAP = new HashMap<>();

    static {
        for (NotificationType type : NotificationType.values()) {
            CODE_MAP.put(type.code, type);
        }
    }

    NotificationType(int code, String description, String iconStyle) {
        this.code = code;
        this.description = description;
        this.iconStyle = iconStyle;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getIconStyle() {
        return iconStyle;
    }

    public static NotificationType fromCode(int code) {
        return CODE_MAP.get(code);
    }

    public static String getDescription(int code) {
        NotificationType type = fromCode(code);
        return type != null ? type.getDescription() : "未知类型";
    }

    public static String getIconStyle(int code) {
        NotificationType type = fromCode(code);
        return type != null ? type.getIconStyle() : "secondary";
    }
}
