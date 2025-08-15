package br.dev.olimpus.dioriachueloecommerce.service;

import br.dev.olimpus.dioriachueloecommerce.dto.StockStatusMessage;

public interface IProductChangeAvailabilityConsumer {

    void receive(final StockStatusMessage message);

}