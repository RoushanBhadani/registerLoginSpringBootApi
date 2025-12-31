package com.registerloginsystem.registerandlogin.services.impl;

import com.registerloginsystem.registerandlogin.dto.NotificationDto;
import com.registerloginsystem.registerandlogin.entities.Notification;
import com.registerloginsystem.registerandlogin.enums.NotificationType;
import com.registerloginsystem.registerandlogin.repositories.NotificationRepository;
import com.registerloginsystem.registerandlogin.services.NotificationService;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;


    @Override
    @Async
    @Transactional
    public void sendEmail(NotificationDto notificationDto) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(notificationDto.getRecipient());
            helper.setSubject(notificationDto.getSubject());
            helper.setText(notificationDto.getBody(), true);

            mailSender.send(mimeMessage);

            Notification saveNotification = Notification.builder()
                    .recipient(notificationDto.getRecipient())
                    .subject(notificationDto.getSubject())
                    .body(notificationDto.getBody())
                    .type(NotificationType.EMAIL)
                    .build();

            notificationRepository.save(saveNotification);

        } catch (Exception e) {
            log.error("Failed to send email to {}", notificationDto.getRecipient(), e);
        }
    }
}
