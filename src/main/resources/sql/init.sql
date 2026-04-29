-- 宠物购物商城管理系统数据库脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS pet_shop_mall DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pet_shop_mall;

-- ============================================
-- 1. 系统管理相关表
-- ============================================

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    avatar VARCHAR(255) COMMENT '头像',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
    description VARCHAR(255) COMMENT '角色描述',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色表';

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_user_role (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- ============================================
-- 2. 商家管理相关表
-- ============================================

-- 商家表
CREATE TABLE IF NOT EXISTS merchant (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    merchant_name VARCHAR(100) NOT NULL COMMENT '商家名称',
    merchant_code VARCHAR(50) NOT NULL UNIQUE COMMENT '商家编码',
    contact_person VARCHAR(50) COMMENT '联系人',
    contact_phone VARCHAR(20) COMMENT '联系电话',
    address VARCHAR(255) COMMENT '地址',
    business_license VARCHAR(255) COMMENT '营业执照',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 商家经营额度配置表
CREATE TABLE IF NOT EXISTS merchant_quota (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    quota_type TINYINT NOT NULL COMMENT '额度类型：1-年度，2-月度',
    quota_year INT COMMENT '额度年份',
    quota_month INT COMMENT '额度月份',
    total_quota DECIMAL(15,2) NOT NULL COMMENT '总经营额度',
    used_quota DECIMAL(15,2) DEFAULT 0 COMMENT '已使用额度',
    warning_threshold DECIMAL(5,2) DEFAULT 80.00 COMMENT '预警阈值（百分比）',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_quota_type (quota_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家经营额度配置表';

-- ============================================
-- 3. 商品管理相关表
-- ============================================

-- 商品类别表
CREATE TABLE IF NOT EXISTS product_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    category_name VARCHAR(50) NOT NULL COMMENT '类别名称',
    parent_id BIGINT DEFAULT 0 COMMENT '父类别ID',
    category_code VARCHAR(50) NOT NULL UNIQUE COMMENT '类别编码',
    sort_order INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品类别表';

-- 商品表
CREATE TABLE IF NOT EXISTS product (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    product_name VARCHAR(200) NOT NULL COMMENT '商品名称',
    product_code VARCHAR(50) NOT NULL UNIQUE COMMENT '商品编码',
    category_id BIGINT NOT NULL COMMENT '商品类别ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    price DECIMAL(10,2) NOT NULL COMMENT '商品价格',
    original_price DECIMAL(10,2) COMMENT '原价',
    unit VARCHAR(20) COMMENT '单位',
    specification VARCHAR(255) COMMENT '规格',
    description TEXT COMMENT '商品描述',
    main_image VARCHAR(255) COMMENT '主图',
    images TEXT COMMENT '商品图片（JSON数组）',
    status TINYINT DEFAULT 0 COMMENT '状态：0-待上架，1-已上架，2-已下架',
    shelf_time DATETIME COMMENT '上架时间',
    off_shelf_time DATETIME COMMENT '下架时间',
    on_shelf_days INT DEFAULT 0 COMMENT '上架天数',
    after_sale_count INT DEFAULT 0 COMMENT '售后次数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_category_id (category_id),
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- 商品上架审核表
CREATE TABLE IF NOT EXISTS product_audit (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    audit_type TINYINT NOT NULL COMMENT '审核类型：1-上架审核，2-下架审核',
    audit_status TINYINT DEFAULT 0 COMMENT '审核状态：0-待审核，1-审核通过，2-审核不通过',
    applicant_id BIGINT NOT NULL COMMENT '申请人ID',
    applicant_name VARCHAR(50) COMMENT '申请人名称',
    apply_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    auditor_id BIGINT COMMENT '审核人ID',
    auditor_name VARCHAR(50) COMMENT '审核人名称',
    audit_time DATETIME COMMENT '审核时间',
    audit_opinion TEXT COMMENT '审核意见',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_product_id (product_id),
    INDEX idx_audit_status (audit_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品上架审核表';

-- ============================================
-- 4. 库存管理相关表
-- ============================================

-- 库存表
CREATE TABLE IF NOT EXISTS inventory (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    warehouse_name VARCHAR(100) COMMENT '仓库名称',
    warehouse_location VARCHAR(255) COMMENT '仓库位置',
    stock_quantity INT NOT NULL DEFAULT 0 COMMENT '库存数量',
    min_stock_warning INT DEFAULT 10 COMMENT '最低库存预警值',
    max_stock INT DEFAULT 1000 COMMENT '最高库存',
    last_in_time DATETIME COMMENT '最后入库时间',
    last_out_time DATETIME COMMENT '最后出库时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    UNIQUE KEY uk_product_merchant (product_id, merchant_id),
    INDEX idx_product_id (product_id),
    INDEX idx_merchant_id (merchant_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- 库存盘点表
CREATE TABLE IF NOT EXISTS inventory_check (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    check_no VARCHAR(50) NOT NULL UNIQUE COMMENT '盘点单号',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    check_type TINYINT DEFAULT 1 COMMENT '盘点类型：1-全盘，2-抽盘',
    check_status TINYINT DEFAULT 0 COMMENT '盘点状态：0-进行中，1-已完成',
    checker_id BIGINT NOT NULL COMMENT '盘点人ID',
    checker_name VARCHAR(50) COMMENT '盘点人名称',
    check_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '盘点时间',
    total_product_count INT DEFAULT 0 COMMENT '盘点商品总数',
    difference_count INT DEFAULT 0 COMMENT '差异商品数量',
    report_generated TINYINT DEFAULT 0 COMMENT '是否生成报告：0-否，1-是',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_check_status (check_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存盘点表';

-- 库存盘点明细表
CREATE TABLE IF NOT EXISTS inventory_check_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    check_id BIGINT NOT NULL COMMENT '盘点单ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    product_name VARCHAR(200) COMMENT '商品名称',
    book_quantity INT NOT NULL COMMENT '账面库存',
    actual_quantity INT NOT NULL COMMENT '实际库存',
    difference_quantity INT COMMENT '差异数量',
    difference_type TINYINT COMMENT '差异类型：1-盘盈，2-盘亏，3-正常',
    check_remark TEXT COMMENT '盘点备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_check_id (check_id),
    INDEX idx_product_id (product_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存盘点明细表';

-- 补货建议表
CREATE TABLE IF NOT EXISTS replenish_suggestion (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    current_stock INT NOT NULL COMMENT '当前库存',
    min_stock_warning INT NOT NULL COMMENT '最低库存预警',
    suggest_quantity INT COMMENT '建议补货数量',
    suggest_reason VARCHAR(255) COMMENT '建议原因',
    status TINYINT DEFAULT 0 COMMENT '状态：0-待处理，1-已处理',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='补货建议表';

-- ============================================
-- 5. 订单管理相关表
-- ============================================

-- 订单表
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    order_no VARCHAR(50) NOT NULL UNIQUE COMMENT '订单编号',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    customer_name VARCHAR(50) COMMENT '客户姓名',
    customer_phone VARCHAR(20) COMMENT '客户电话',
    customer_address VARCHAR(255) COMMENT '客户地址',
    total_amount DECIMAL(15,2) NOT NULL COMMENT '订单总金额',
    discount_amount DECIMAL(15,2) DEFAULT 0 COMMENT '优惠金额',
    payable_amount DECIMAL(15,2) NOT NULL COMMENT '应付金额',
    paid_amount DECIMAL(15,2) DEFAULT 0 COMMENT '实付金额',
    order_status TINYINT DEFAULT 0 COMMENT '订单状态：0-待付款，1-待发货，2-已发货，3-已收货，4-已完成，5-已取消',
    pay_time DATETIME COMMENT '支付时间',
    delivery_time DATETIME COMMENT '发货时间',
    receive_time DATETIME COMMENT '收货时间',
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_order_status (order_status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 订单明细表
CREATE TABLE IF NOT EXISTS order_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    product_name VARCHAR(200) COMMENT '商品名称',
    product_code VARCHAR(50) COMMENT '商品编码',
    specification VARCHAR(255) COMMENT '商品规格',
    unit_price DECIMAL(10,2) NOT NULL COMMENT '单价',
    quantity INT NOT NULL COMMENT '数量',
    total_amount DECIMAL(15,2) NOT NULL COMMENT '小计金额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_order_id (order_id),
    INDEX idx_product_id (product_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- 发货配送表
CREATE TABLE IF NOT EXISTS delivery (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    delivery_no VARCHAR(50) NOT NULL UNIQUE COMMENT '配送单号',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    logistics_company VARCHAR(100) COMMENT '物流公司',
    logistics_no VARCHAR(100) COMMENT '物流单号',
    sender_name VARCHAR(50) COMMENT '发货人姓名',
    sender_phone VARCHAR(20) COMMENT '发货人电话',
    sender_address VARCHAR(255) COMMENT '发货人地址',
    receiver_name VARCHAR(50) COMMENT '收货人姓名',
    receiver_phone VARCHAR(20) COMMENT '收货人电话',
    receiver_address VARCHAR(255) COMMENT '收货人地址',
    delivery_status TINYINT DEFAULT 0 COMMENT '配送状态：0-待发货，1-已发货，2-运输中，3-已送达，4-已签收',
    delivery_time DATETIME COMMENT '发货时间',
    receive_time DATETIME COMMENT '签收时间',
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_order_id (order_id),
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_delivery_status (delivery_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='发货配送表';

-- ============================================
-- 6. 售后管理相关表
-- ============================================

-- 售后维权表
CREATE TABLE IF NOT EXISTS after_sale (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    after_sale_no VARCHAR(50) NOT NULL UNIQUE COMMENT '售后单号',
    order_id BIGINT NOT NULL COMMENT '订单ID',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    customer_name VARCHAR(50) COMMENT '客户姓名',
    customer_phone VARCHAR(20) COMMENT '客户电话',
    after_sale_type TINYINT NOT NULL COMMENT '售后类型：1-退货，2-换货，3-退款',
    after_sale_reason VARCHAR(255) COMMENT '售后原因',
    after_sale_description TEXT COMMENT '售后描述',
    evidence_images TEXT COMMENT '凭证图片（JSON数组）',
    after_sale_status TINYINT DEFAULT 0 COMMENT '售后状态：0-待处理，1-处理中，2-已完成，3-已拒绝',
    apply_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    process_time DATETIME COMMENT '处理时间',
    process_user_id BIGINT COMMENT '处理人ID',
    process_user_name VARCHAR(50) COMMENT '处理人名称',
    process_result TEXT COMMENT '处理结果',
    refund_amount DECIMAL(15,2) COMMENT '退款金额',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_order_id (order_id),
    INDEX idx_product_id (product_id),
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_after_sale_status (after_sale_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='售后维权表';

-- ============================================
-- 7. 质检维保管理相关表
-- ============================================

-- 商品质检保养方案表
CREATE TABLE IF NOT EXISTS inspection_plan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    plan_name VARCHAR(100) NOT NULL COMMENT '方案名称',
    category_id BIGINT NOT NULL COMMENT '商品类别ID',
    inspection_cycle TINYINT NOT NULL COMMENT '质检周期：1-每月，2-每季度，3-每半年，4-每年',
    inspection_items TEXT COMMENT '质检项目（JSON数组）',
    maintenance_items TEXT COMMENT '保养项目（JSON数组）',
    standard_description TEXT COMMENT '标准说明',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_category_id (category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品质检保养方案表';

-- 商品质检记录表
CREATE TABLE IF NOT EXISTS product_inspection (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    inspection_no VARCHAR(50) NOT NULL UNIQUE COMMENT '质检单号',
    product_id BIGINT NOT NULL COMMENT '商品ID',
    merchant_id BIGINT NOT NULL COMMENT '商家ID',
    plan_id BIGINT COMMENT '质检方案ID',
    inspection_type TINYINT NOT NULL COMMENT '质检类型：1-入库质检，2-定期质检，3-售后质检',
    inspection_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '质检时间',
    inspector_id BIGINT COMMENT '质检人ID',
    inspector_name VARCHAR(50) COMMENT '质检人名称',
    quality_status TINYINT NOT NULL COMMENT '质量状态：1-合格，2-不合格，3-待复检',
    inspection_result TEXT COMMENT '质检结果',
    inspection_items TEXT COMMENT '质检项目详情（JSON数组）',
    next_inspection_time DATETIME COMMENT '下次质检时间',
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_product_id (product_id),
    INDEX idx_merchant_id (merchant_id),
    INDEX idx_quality_status (quality_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品质检记录表';

-- ============================================
-- 8. 审批流程相关表
-- ============================================

-- 审批流程配置表
CREATE TABLE IF NOT EXISTS approval_process (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    process_name VARCHAR(100) NOT NULL COMMENT '流程名称',
    process_code VARCHAR(50) NOT NULL UNIQUE COMMENT '流程编码',
    process_type TINYINT NOT NULL COMMENT '流程类型：1-商品上架，2-商品下架，3-额度超限，4-售后处理',
    approval_levels INT DEFAULT 1 COMMENT '审批层级',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批流程配置表';

-- 审批流程节点表
CREATE TABLE IF NOT EXISTS approval_node (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    process_id BIGINT NOT NULL COMMENT '流程ID',
    node_name VARCHAR(50) NOT NULL COMMENT '节点名称',
    node_level INT NOT NULL COMMENT '节点层级',
    approver_role_id BIGINT COMMENT '审批角色ID',
    approver_user_id BIGINT COMMENT '审批人ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_process_id (process_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批流程节点表';

-- 审批记录表
CREATE TABLE IF NOT EXISTS approval_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    business_id BIGINT NOT NULL COMMENT '业务ID',
    business_type TINYINT NOT NULL COMMENT '业务类型：1-商品上架，2-商品下架，3-额度超限，4-售后处理',
    process_id BIGINT NOT NULL COMMENT '流程ID',
    current_node_id BIGINT COMMENT '当前节点ID',
    current_node_name VARCHAR(50) COMMENT '当前节点名称',
    approval_status TINYINT DEFAULT 0 COMMENT '审批状态：0-待审批，1-审批中，2-审批通过，3-审批不通过',
    applicant_id BIGINT NOT NULL COMMENT '申请人ID',
    applicant_name VARCHAR(50) COMMENT '申请人名称',
    apply_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    approval_content TEXT COMMENT '审批内容（JSON格式）',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_business_type (business_type),
    INDEX idx_approval_status (approval_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批记录表';

-- 审批详细记录表
CREATE TABLE IF NOT EXISTS approval_detail (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    approval_id BIGINT NOT NULL COMMENT '审批记录ID',
    node_id BIGINT NOT NULL COMMENT '节点ID',
    node_name VARCHAR(50) COMMENT '节点名称',
    approver_id BIGINT COMMENT '审批人ID',
    approver_name VARCHAR(50) COMMENT '审批人名称',
    approval_opinion TINYINT COMMENT '审批意见：1-通过，2-不通过，3-退回',
    approval_remark TEXT COMMENT '审批备注',
    approval_time DATETIME COMMENT '审批时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_approval_id (approval_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批详细记录表';

-- ============================================
-- 9. 通知提醒相关表
-- ============================================

-- 通知提醒表
CREATE TABLE IF NOT EXISTS notification (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    notification_no VARCHAR(50) NOT NULL UNIQUE COMMENT '通知编号',
    notification_type TINYINT NOT NULL COMMENT '通知类型：1-库存预警，2-订单发货，3-售后待处理，4-审批待办，5-活动审核',
    title VARCHAR(200) NOT NULL COMMENT '通知标题',
    content TEXT COMMENT '通知内容',
    business_id BIGINT COMMENT '关联业务ID',
    merchant_id BIGINT COMMENT '商家ID',
    receiver_id BIGINT NOT NULL COMMENT '接收人ID',
    receiver_name VARCHAR(50) COMMENT '接收人名称',
    is_read TINYINT DEFAULT 0 COMMENT '是否已读：0-未读，1-已读',
    read_time DATETIME COMMENT '阅读时间',
    push_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '推送时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    INDEX idx_receiver_id (receiver_id),
    INDEX idx_is_read (is_read),
    INDEX idx_notification_type (notification_type),
    INDEX idx_push_time (push_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='通知提醒表';

-- ============================================
-- 初始化数据
-- ============================================

-- 初始化角色数据
INSERT INTO sys_role (role_name, role_code, description, status) VALUES 
('超级管理员', 'SUPER_ADMIN', '系统超级管理员，拥有所有权限', 1),
('管理员', 'ADMIN', '系统管理员', 1),
('商家管理员', 'MERCHANT_ADMIN', '商家管理员', 1),
('库存管理员', 'INVENTORY_ADMIN', '库存管理员', 1),
('财务管理员', 'FINANCE_ADMIN', '财务管理员', 1),
('普通用户', 'USER', '普通用户', 1);

-- 初始化用户数据（密码：123456，加密后）
INSERT INTO sys_user (username, password, real_name, phone, email, status) VALUES 
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '系统管理员', '13800138000', 'admin@petshop.com', 1),
('merchant', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '商家管理员', '13800138001', 'merchant@petshop.com', 1);

-- 初始化用户角色关联
INSERT INTO sys_user_role (user_id, role_id) VALUES 
(1, 1), (1, 2), (2, 3);

-- 初始化商品类别
INSERT INTO product_category (category_name, parent_id, category_code, sort_order, status) VALUES 
('宠物食品', 0, 'PET_FOOD', 1, 1),
('宠物用品', 0, 'PET_SUPPLIES', 2, 1),
('宠物玩具', 0, 'PET_TOYS', 3, 1),
('宠物医疗', 0, 'PET_MEDICAL', 4, 1);

-- 初始化审批流程
INSERT INTO approval_process (process_name, process_code, process_type, approval_levels, status) VALUES 
('商品上架审批', 'PRODUCT_ON_SHELF', 1, 2, 1),
('商品下架审批', 'PRODUCT_OFF_SHELF', 2, 1, 1),
('额度超限审批', 'QUOTA_EXCEED', 3, 3, 1),
('售后处理审批', 'AFTER_SALE', 4, 2, 1);
