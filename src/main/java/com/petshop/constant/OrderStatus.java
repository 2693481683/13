package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 订单状态枚举
 */
public enum OrderStatus {

    PENDING_PAYMENT(0, "待付款", "warning"),
    PENDING_SHIPMENT(1, "待发货", "info"),
    SHIPPED(2, "已发货", "primary"),
    RECEIVED(3, "已收货", "success"),
    COMPLETED(4, "已完成", "success"),
    CANCELLED(5, "已取消", "secondary");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, OrderStatus> CODE_MAP = new HashMap<>();

    static {
        for (OrderStatus status : OrderStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    OrderStatus(int code, String description, String style) {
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

    public static OrderStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, CANCELLED);
    }

    public static String getDescription(int code) {
        OrderStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        OrderStatus status = fromCode(code);
        return status.getStyle();
    }

    public boolean isCancellable() {
        return this == PENDING_PAYMENT || this == PENDING_SHIPMENT;
    }

    public boolean isShippable() {
        return this == PENDING_SHIPMENT;
    }

    public boolean isReceivable() {
        return this == SHIPPED;
    }
}
