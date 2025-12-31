package com.registerloginsystem.registerandlogin.services;

import com.registerloginsystem.registerandlogin.dto.NotificationDto;

public interface NotificationService {
    void sendEmail(NotificationDto notificationDto);
}
