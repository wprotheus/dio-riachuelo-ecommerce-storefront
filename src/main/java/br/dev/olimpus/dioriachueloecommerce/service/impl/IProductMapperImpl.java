package br.dev.olimpus.dioriachueloecommerce.service.impl;

import br.dev.olimpus.dioriachueloecommerce.controller.request.ProductSaveRequest;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductAvailableResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductDetailResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductSavedResponse;
import br.dev.olimpus.dioriachueloecommerce.dto.ProductInfoDTO;
import br.dev.olimpus.dioriachueloecommerce.entity.ProductEntity;
import br.dev.olimpus.dioriachueloecommerce.mapper.IProductMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class IProductMapperImpl implements IProductMapper {

    @Override
    public ProductInfoDTO toDTO(ProductEntity entity, BigDecimal price) {
        if (entity == null && price == null)
            return null;

        UUID id = null;
        String name = null;

        if (entity != null) {
            id = entity.getId();
            name = entity.getName();
        }
        BigDecimal finalPrice = null;
        finalPrice = price;
        return new ProductInfoDTO(id, name, finalPrice);
    }

    @Override
    public ProductEntity toEntity(ProductSaveRequest request) {
        return null;
    }

    @Override
    public ProductSavedResponse toResponse(ProductEntity entity) {
        return null;
    }

    @Override
    public List<ProductAvailableResponse> toResponse(List<ProductEntity> entities) {
        return List.of();
    }

    @Override
    public ProductDetailResponse toResponse(ProductInfoDTO dto) {
        return null;
    }
}
