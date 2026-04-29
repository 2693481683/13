package com.petshop.service;

import com.petshop.constant.DeliveryStatus;
import com.petshop.constant.OrderStatus;
import com.petshop.entity.Delivery;
import com.petshop.entity.OrderItem;
import com.petshop.entity.Orders;
import com.petshop.repository.DeliveryRepository;
import com.petshop.repository.OrderItemRepository;
import com.petshop.repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * 订单服务类
 */
@Service
public class OrderService {

    @Autowired
    private OrdersRepository ordersRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private MerchantQuotaService merchantQuotaService;

    /**
     * 分页查询订单
     */
    public Page<Orders> findOrders(String orderNo, Long merchantId, Integer orderStatus, 
                                     LocalDateTime startTime, LocalDateTime endTime, Pageable pageable) {
        return ordersRepository.findByConditions(orderNo, merchantId, orderStatus, startTime, endTime, pageable);
    }

    /**
     * 根据ID查询订单
     */
    public Optional<Orders> findById(Long id) {
        return ordersRepository.findById(id);
    }

    /**
     * 根据订单号查询订单
     */
    public Optional<Orders> findByOrderNo(String orderNo) {
        return ordersRepository.findByOrderNo(orderNo);
    }

    /**
     * 创建订单
     */
    @Transactional
    public Orders createOrder(Orders order, List<OrderItem> items) {
        if (!merchantQuotaService.checkQuotaAvailable(order.getMerchantId(), order.getTotalAmount())) {
            throw new RuntimeException("商家额度不足，请先申请额度");
        }

        order.setOrderNo(generateOrderNo());
        order.setOrderStatus(OrderStatus.PENDING_PAYMENT.getCode());
        order.setCreateTime(LocalDateTime.now());
        
        Orders savedOrder = ordersRepository.save(order);
        
        for (OrderItem item : items) {
            item.setOrderId(savedOrder.getId());
            orderItemRepository.save(item);
        }
        
        return savedOrder;
    }

    /**
     * 支付订单
     */
    @Transactional
    public void payOrder(Long orderId) {
        Optional<Orders> orderOpt = ordersRepository.findById(orderId);
        if (!orderOpt.isPresent()) {
            throw new RuntimeException("订单不存在");
        }
        
        Orders order = orderOpt.get();
        if (order.getOrderStatus() != OrderStatus.PENDING_PAYMENT.getCode()) {
            throw new RuntimeException("订单状态不正确");
        }
        
        order.setOrderStatus(OrderStatus.PENDING_SHIPMENT.getCode());
        order.setPayTime(LocalDateTime.now());
        order.setPaidAmount(order.getPayableAmount());
        ordersRepository.save(order);
        
        merchantQuotaService.updateUsedQuota(order.getMerchantId(), order.getPaidAmount());
    }

    /**
     * 发货
     */
    @Transactional
    public Delivery shipOrder(Long orderId, String logisticsCompany, String logisticsNo,
                               String senderName, String senderPhone, String senderAddress) {
        Optional<Orders> orderOpt = ordersRepository.findById(orderId);
        if (!orderOpt.isPresent()) {
            throw new RuntimeException("订单不存在");
        }
        
        Orders order = orderOpt.get();
        if (order.getOrderStatus() != OrderStatus.PENDING_SHIPMENT.getCode()) {
            throw new RuntimeException("订单状态不正确，无法发货");
        }

        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        for (OrderItem item : items) {
            inventoryService.stockOut(item.getProductId(), order.getMerchantId(), item.getQuantity());
        }

        Delivery delivery = new Delivery();
        delivery.setDeliveryNo(generateDeliveryNo());
        delivery.setOrderId(orderId);
        delivery.setMerchantId(order.getMerchantId());
        delivery.setLogisticsCompany(logisticsCompany);
        delivery.setLogisticsNo(logisticsNo);
        delivery.setSenderName(senderName);
        delivery.setSenderPhone(senderPhone);
        delivery.setSenderAddress(senderAddress);
        delivery.setReceiverName(order.getCustomerName());
        delivery.setReceiverPhone(order.getCustomerPhone());
        delivery.setReceiverAddress(order.getCustomerAddress());
        delivery.setDeliveryStatus(DeliveryStatus.SHIPPED.getCode());
        delivery.setDeliveryTime(LocalDateTime.now());
        
        Delivery savedDelivery = deliveryRepository.save(delivery);

        order.setOrderStatus(OrderStatus.SHIPPED.getCode());
        order.setDeliveryTime(LocalDateTime.now());
        ordersRepository.save(order);

        return savedDelivery;
    }

    /**
     * 确认收货
     */
    @Transactional
    public void receiveOrder(Long orderId) {
        Optional<Orders> orderOpt = ordersRepository.findById(orderId);
        if (!orderOpt.isPresent()) {
            throw new RuntimeException("订单不存在");
        }
        
        Orders order = orderOpt.get();
        if (order.getOrderStatus() != OrderStatus.SHIPPED.getCode()) {
            throw new RuntimeException("订单状态不正确");
        }

        Optional<Delivery> deliveryOpt = deliveryRepository.findByOrderId(orderId);
        if (deliveryOpt.isPresent()) {
            Delivery delivery = deliveryOpt.get();
            delivery.setDeliveryStatus(DeliveryStatus.RECEIVED.getCode());
            delivery.setReceiveTime(LocalDateTime.now());
            deliveryRepository.save(delivery);
        }

        order.setOrderStatus(OrderStatus.COMPLETED.getCode());
        order.setReceiveTime(LocalDateTime.now());
        ordersRepository.save(order);
    }

    /**
     * 取消订单
     */
    @Transactional
    public void cancelOrder(Long orderId) {
        Optional<Orders> orderOpt = ordersRepository.findById(orderId);
        if (!orderOpt.isPresent()) {
            throw new RuntimeException("订单不存在");
        }
        
        Orders order = orderOpt.get();
        if (!OrderStatus.fromCode(order.getOrderStatus()).isCancellable()) {
            throw new RuntimeException("订单已发货，无法取消");
        }

        order.setOrderStatus(OrderStatus.CANCELLED.getCode());
        ordersRepository.save(order);
    }

    /**
     * 查询订单明细
     */
    public List<OrderItem> findOrderItems(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }

    /**
     * 生成订单号
     */
    private String generateOrderNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = String.valueOf((int) ((Math.random() * 9 + 1) * 1000));
        return "ORD" + dateStr + random;
    }

    /**
     * 生成配送单号
     */
    private String generateDeliveryNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "DLV" + dateStr;
    }
}
