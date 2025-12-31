package com.registerloginsystem.registerandlogin.repositories;

import com.registerloginsystem.registerandlogin.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
