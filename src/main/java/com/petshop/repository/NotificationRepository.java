package com.petshop.repository;

import com.petshop.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 通知提醒数据访问层
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByReceiverId(Long receiverId);

    List<Notification> findByReceiverIdAndIsRead(Long receiverId, Integer isRead);

    Page<Notification> findByReceiverId(Long receiverId, Pageable pageable);

    Page<Notification> findByReceiverIdAndIsRead(Long receiverId, Integer isRead, Pageable pageable);

    @Query("SELECT COUNT(n) FROM Notification n WHERE n.receiverId = :receiverId AND n.isRead = 0")
    Long countUnreadByReceiverId(@Param("receiverId") Long receiverId);

    @Query("SELECT n FROM Notification n WHERE (:receiverId IS NULL OR n.receiverId = :receiverId) " +
           "AND (:notificationType IS NULL OR n.notificationType = :notificationType) " +
           "AND (:isRead IS NULL OR n.isRead = :isRead)")
    Page<Notification> findByConditions(
            @Param("receiverId") Long receiverId,
            @Param("notificationType") Integer notificationType,
            @Param("isRead") Integer isRead,
            Pageable pageable);
}
