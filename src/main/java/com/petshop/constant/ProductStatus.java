package com.petshop.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * 商品状态枚举
 */
public enum ProductStatus {

    PENDING_ON_SHELF(0, "待上架", "warning"),
    ON_SHELF(1, "已上架", "success"),
    OFF_SHELF(2, "已下架", "secondary");

    private final int code;
    private final String description;
    private final String style;

    private static final Map<Integer, ProductStatus> CODE_MAP = new HashMap<>();

    static {
        for (ProductStatus status : ProductStatus.values()) {
            CODE_MAP.put(status.code, status);
        }
    }

    ProductStatus(int code, String description, String style) {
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

    public static ProductStatus fromCode(int code) {
        return CODE_MAP.getOrDefault(code, PENDING_ON_SHELF);
    }

    public static String getDescription(int code) {
        ProductStatus status = fromCode(code);
        return status.getDescription();
    }

    public static String getStyle(int code) {
        ProductStatus status = fromCode(code);
        return status.getStyle();
    }

    public boolean canApplyOnShelf() {
        return this == PENDING_ON_SHELF;
    }

    public boolean canApplyOffShelf() {
        return this == ON_SHELF;
    }
}
