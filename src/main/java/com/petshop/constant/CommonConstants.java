package com.petshop.constant;

/**
 * 系统通用常量类
 */
public class CommonConstants {

    // ==================== 分页相关 ====================
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int DEFAULT_PAGE = 0;
    public static final int MAX_PAGE_SIZE = 100;

    // ==================== 状态相关 ====================
    public static final int STATUS_ENABLED = 1;
    public static final int STATUS_DISABLED = 0;

    // ==================== 逻辑删除相关 ====================
    public static final int NOT_DELETED = 0;
    public static final int DELETED = 1;

    // ==================== 预警阈值相关 ====================
    public static final java.math.BigDecimal DEFAULT_WARNING_THRESHOLD = new java.math.BigDecimal("80.00");

    // ==================== 库存相关 ====================
    public static final int DEFAULT_MIN_STOCK_WARNING = 10;
    public static final int DEFAULT_MAX_STOCK = 1000;

    // ==================== 密码相关 ====================
    public static final int PASSWORD_MIN_LENGTH = 6;
    public static final int PASSWORD_MAX_LENGTH = 20;

    // ==================== 时间格式相关 ====================
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT = "HH:mm:ss";

    // ==================== 编号前缀相关 ====================
    public static final String ORDER_PREFIX = "ORD";
    public static final String DELIVERY_PREFIX = "DLV";
    public static final String AFTER_SALE_PREFIX = "AS";
    public static final String CHECK_PREFIX = "CK";
    public static final String INSPECTION_PREFIX = "INSP";
    public static final String NOTIFICATION_PREFIX = "NT";

    // ==================== 审批流程类型 ====================
    public static final int PROCESS_TYPE_PRODUCT_ON_SHELF = 1;
    public static final int PROCESS_TYPE_PRODUCT_OFF_SHELF = 2;
    public static final int PROCESS_TYPE_QUOTA_EXCEED = 3;
    public static final int PROCESS_TYPE_AFTER_SALE = 4;

    // ==================== 敏感操作列表（需要二次验证） ====================
    public static final String[] SENSITIVE_OPERATIONS = {
            "订单支付",
            "订单取消",
            "订单退款",
            "商品上架审核通过",
            "商品下架审核通过",
            "额度超限审批通过",
            "库存调整",
            "用户删除",
            "权限修改"
    };

    // ==================== 角色编码 ====================
    public static final String ROLE_SUPER_ADMIN = "SUPER_ADMIN";
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_MERCHANT_ADMIN = "MERCHANT_ADMIN";
    public static final String ROLE_INVENTORY_ADMIN = "INVENTORY_ADMIN";
    public static final String ROLE_FINANCE_ADMIN = "FINANCE_ADMIN";
    public static final String ROLE_USER = "USER";

    // ==================== 缓存键前缀 ====================
    public static final String CACHE_PREFIX_USER = "user:";
    public static final String CACHE_PREFIX_PRODUCT = "product:";
    public static final String CACHE_PREFIX_ORDER = "order:";
    public static final String CACHE_PREFIX_NOTIFICATION = "notification:";

    private CommonConstants() {
        // 私有构造函数，防止实例化
    }
}
