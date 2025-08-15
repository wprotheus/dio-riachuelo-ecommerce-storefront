package br.dev.olimpus.dioriachueloecommerce.service.impl;

import br.dev.olimpus.dioriachueloecommerce.dto.StockStatusMessage;
import br.dev.olimpus.dioriachueloecommerce.service.IProductChangeAvailabilityConsumer;
import br.dev.olimpus.dioriachueloecommerce.service.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class ProductChangeAvailabilityConsumerImpl implements IProductChangeAvailabilityConsumer {

    private final IProductService service;

    @RabbitListener(queues = "${spring.rabbitmq.queue.product-change-availability}")
    @Override
    public void receive(final StockStatusMessage message) {
        service.changeActivated(message.id(), message.active());
    }

}