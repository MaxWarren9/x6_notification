package com.x6.x6_notification.rabbit;

import com.x6.x6_notification.dto.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderEventListener {

    @RabbitListener(queues = "${app.rabbitmq.queue}", containerFactory = "rabbitListenerContainerFactory")
    public void listen(OrderCreatedEvent event) {

        log.info("=================================");
        log.info(" NEW ORDER RECEIVED ");
        log.info(" Order ID: {}", event.getOrderId());
        log.info(" User ID: {}", event.getUserId());
        log.info(" Total: {}", event.getTotalPrice());

        event.getItems().forEach(i -> log.info("  Product: {} | Qty: {} | Price: {}",
                i.getProductId(),
                i.getQuantity(),
                i.getPrice()
        ));

        log.info("=================================");
    }
}