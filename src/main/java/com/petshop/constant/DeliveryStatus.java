package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 配送状态枚举
 */
public enum DeliveryStatus {

    PENDING_SHIPMENT(0, "待发货", "warning"),
    SHIPPED(1, "已发货", "primary"),
    IN_TRANSIT(2, "运输中", "info"),
    DELIVERED(3, "已送达", "success"),
    RECEIVED(4, "已签收", "success");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, DeliveryStatus> CODE_MAP = new HashMap<>();

    static {
        for (DeliveryStatus status : DeliveryStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    DeliveryStatus(int code, String description, String style) {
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

    public static DeliveryStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING_SHIPMENT);
    }

    public static String getDescription(int code) {
        DeliveryStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        DeliveryStatus status = fromCode(code);
        return status.getStyle();
    }
}
