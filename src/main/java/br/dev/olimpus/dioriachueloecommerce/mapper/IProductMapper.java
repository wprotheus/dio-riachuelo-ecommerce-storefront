package br.dev.olimpus.dioriachueloecommerce.mapper;

import br.dev.olimpus.dioriachueloecommerce.controller.request.ProductSaveRequest;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductAvailableResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductDetailResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductSavedResponse;
import br.dev.olimpus.dioriachueloecommerce.dto.ProductInfoDTO;
import br.dev.olimpus.dioriachueloecommerce.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.util.List;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface IProductMapper {

    ProductInfoDTO toDTO(final ProductEntity entity, final BigDecimal price);

    @Mapping(target = "active", constant = "false")
    ProductEntity toEntity(final ProductSaveRequest request);

    ProductSavedResponse toResponse(final ProductEntity entity);

    List<ProductAvailableResponse> toResponse(final List<ProductEntity> entities);

    ProductDetailResponse toResponse(final ProductInfoDTO dto);
}
