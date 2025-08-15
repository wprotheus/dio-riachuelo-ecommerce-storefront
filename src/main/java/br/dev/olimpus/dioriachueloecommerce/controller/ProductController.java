package br.dev.olimpus.dioriachueloecommerce.controller;

import br.dev.olimpus.dioriachueloecommerce.controller.request.ProductSaveRequest;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductAvailableResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductDetailResponse;
import br.dev.olimpus.dioriachueloecommerce.controller.response.ProductSavedResponse;
import br.dev.olimpus.dioriachueloecommerce.mapper.IProductMapper;
import br.dev.olimpus.dioriachueloecommerce.service.IProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@Slf4j
@RestController
@RequestMapping("products")
@AllArgsConstructor
public class ProductController {

    /*@GetMapping("test")
    void test(){
        log.info("testing 123...");
    }*/

    private final IProductService service;
    private final IProductMapper mapper;

    @PostMapping
    @ResponseStatus(CREATED)
    ProductSavedResponse create(@RequestBody final ProductSaveRequest request){
        var entity = mapper.toEntity(request);
        entity = service.save(entity);
        return mapper.toResponse(entity);
    }

    @PostMapping("{id}/purchase")
    @ResponseStatus(NO_CONTENT)
    void purchase(@PathVariable final UUID id){
        service.purchase(id);
    }

    @GetMapping
    List<ProductAvailableResponse> listAvailable(){
        var entities = service.findAllActive();
        return mapper.toResponse(entities);
    }

    @GetMapping("{id}")
    ProductDetailResponse findById(@PathVariable final UUID id){
        var dto = service.findInfo(id);
        return mapper.toResponse(dto);
    }
}
