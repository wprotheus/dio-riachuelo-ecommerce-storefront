package br.dev.olimpus.dioriachueloecommerce.dto;

import java.util.UUID;

public record StockStatusMessage(UUID id, String status) {

    public boolean active(){
        return status.equals("AVAILABLE");
    }

}
