package com.petshop.service;

import com.petshop.entity.Notification;
import com.petshop.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 通知提醒服务类
 */
@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    /**
     * 通知类型常量
     */
    public static final int TYPE_STOCK_WARNING = 1;
    public static final int TYPE_ORDER_SHIP = 2;
    public static final int TYPE_AFTER_SALE = 3;
    public static final int TYPE_APPROVAL = 4;
    public static final int TYPE_ACTIVITY = 5;

    /**
     * 分页查询通知
     */
    public Page<Notification> findNotifications(Long receiverId, Integer notificationType,
                                                  Integer isRead, Pageable pageable) {
        return notificationRepository.findByConditions(receiverId, notificationType, isRead, pageable);
    }

    /**
     * 查询未读通知数量
     */
    public Long countUnread(Long receiverId) {
        return notificationRepository.countUnreadByReceiverId(receiverId);
    }

    /**
     * 发送通知
     */
    @Transactional
    public Notification sendNotification(Integer notificationType, String title, String content,
                                           Long businessId, Long merchantId, Long receiverId, String receiverName) {
        Notification notification = new Notification();
        notification.setNotificationNo(generateNotificationNo());
        notification.setNotificationType(notificationType);
        notification.setTitle(title);
        notification.setContent(content);
        notification.setBusinessId(businessId);
        notification.setMerchantId(merchantId);
        notification.setReceiverId(receiverId);
        notification.setReceiverName(receiverName);
        notification.setIsRead(0);
        notification.setPushTime(LocalDateTime.now());
        
        return notificationRepository.save(notification);
    }

    /**
     * 标记为已读
     */
    @Transactional
    public void markAsRead(Long notificationId) {
        java.util.Optional<Notification> notificationOpt = notificationRepository.findById(notificationId);
        if (notificationOpt.isPresent()) {
            Notification notification = notificationOpt.get();
            notification.setIsRead(1);
            notification.setReadTime(LocalDateTime.now());
            notificationRepository.save(notification);
        }
    }

    /**
     * 批量标记为已读
     */
    @Transactional
    public void markAllAsRead(Long receiverId) {
        List<Notification> notifications = notificationRepository.findByReceiverIdAndIsRead(receiverId, 0);
        for (Notification notification : notifications) {
            notification.setIsRead(1);
            notification.setReadTime(LocalDateTime.now());
            notificationRepository.save(notification);
        }
    }

    /**
     * 发送库存预警通知
     */
    public void sendStockWarning(Long merchantId, Long receiverId, String receiverName,
                                   String productName, Integer currentStock, Integer minStock) {
        String title = "库存预警通知";
        String content = String.format("商品【%s】库存不足，当前库存：%d，最低库存预警：%d，请及时补货。",
                productName, currentStock, minStock);
        sendNotification(TYPE_STOCK_WARNING, title, content, null, merchantId, receiverId, receiverName);
    }

    /**
     * 发送订单发货提醒
     */
    public void sendOrderShipNotice(Long merchantId, Long receiverId, String receiverName,
                                      String orderNo, String customerName) {
        String title = "订单发货提醒";
        String content = String.format("订单【%s】已发货，客户：%s，请关注配送情况。",
                orderNo, customerName);
        sendNotification(TYPE_ORDER_SHIP, title, content, null, merchantId, receiverId, receiverName);
    }

    /**
     * 发送售后待处理通知
     */
    public void sendAfterSaleNotice(Long merchantId, Long receiverId, String receiverName,
                                      String afterSaleNo, String afterSaleReason) {
        String title = "售后待处理通知";
        String content = String.format("售后单【%s】待处理，原因：%s，请及时处理。",
                afterSaleNo, afterSaleReason);
        sendNotification(TYPE_AFTER_SALE, title, content, null, merchantId, receiverId, receiverName);
    }

    /**
     * 发送审批待办通知
     */
    public void sendApprovalNotice(Long merchantId, Long receiverId, String receiverName,
                                     String processName, String applicantName) {
        String title = "审批待办通知";
        String content = String.format("您有新的【%s】待审批，申请人：%s，请及时处理。",
                processName, applicantName);
        sendNotification(TYPE_APPROVAL, title, content, null, merchantId, receiverId, receiverName);
    }

    /**
     * 生成通知编号
     */
    private String generateNotificationNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "NT" + dateStr;
    }
}
