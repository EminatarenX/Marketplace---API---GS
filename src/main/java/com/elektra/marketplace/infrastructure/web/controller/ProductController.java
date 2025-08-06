package com.elektra.marketplace.infrastructure.web.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elektra.marketplace.application.dto.ApiResponse;
import com.elektra.marketplace.application.dto.ProductRequest;
import com.elektra.marketplace.application.dto.ProductResponse;
import com.elektra.marketplace.application.mapper.ProductMapper;
import com.elektra.marketplace.application.usecase.ProductServiceUseCase;
import com.elektra.marketplace.domain.exception.ExceptionApi;
import com.elektra.marketplace.domain.exception.ProductNotFoundException;
import com.elektra.marketplace.domain.model.Product;
import com.elektra.marketplace.infrastructure.common.ConstantHeader;
import com.elektra.marketplace.infrastructure.common.Constants;
import com.elektra.marketplace.infrastructure.common.UtilException;
import com.elektra.marketplace.infrastructure.common.UtilSession;
import com.elektra.marketplace.infrastructure.config.ApplicationConfig;

import io.swagger.annotations.ApiOperation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@CrossOrigin({"http://localhost:3000", "http://localhost:8080"})
public class ProductController {

    private final ProductServiceUseCase productService;
    private final ProductMapper productMapper;
    private final UtilException utilException;
    private final ApplicationConfig appConfig;
    private final UtilSession utilSession;

    @GetMapping
    @ApiOperation(tags = "products", value = "Get all products")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts(
            @RequestHeader Map<String, String> headers
    ) throws ExceptionApi {
        long start = System.currentTimeMillis();
        String idAcceso = sanitizeIdAcceso(headers.get(ConstantHeader.X_ID_ACCESO));
        log.info("GET /api/v1/products - IdAcceso: {}", idAcceso);
        
        List<Product> products = productService.getAllProducts();
        List<ProductResponse> responses = productMapper.toResponseList(products);
        
        ApiResponse<List<ProductResponse>> apiResponse = ApiResponse.<List<ProductResponse>>builder()
                .codigo("200." + appConfig.getMicroserviceName() + "." + appConfig.getIdApi() + "200")
                .mensaje("Productos obtenidos exitosamente")
                .folio(utilSession.getRequestFolio())
                .advertencia(Constants.USAGE_WARNING)
                .data(responses)
                .timestamp(LocalDateTime.now())
                .build();
        
        log.info("Tiempo de procesamiento en ms: {}", (System.currentTimeMillis() - start));
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    @ApiOperation(tags = "products", value = "Get product by ID")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(
            @PathVariable String id,
            @RequestHeader Map<String, String> headers
    ) throws ExceptionApi {
        long start = System.currentTimeMillis();
        String idAcceso = sanitizeIdAcceso(headers.get(ConstantHeader.X_ID_ACCESO));
        log.info("GET /api/v1/products/{} - IdAcceso: {}", id, idAcceso);
        
        Product product = productService.getProductById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        ProductResponse response = productMapper.toResponse(product);
        
        ApiResponse<ProductResponse> apiResponse = ApiResponse.<ProductResponse>builder()
                .codigo("200." + appConfig.getMicroserviceName() + "." + appConfig.getIdApi() + "200")
                .mensaje("Producto obtenido exitosamente")
                .folio(utilSession.getRequestFolio())
                .advertencia(Constants.USAGE_WARNING)
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
        
        log.info("Tiempo de procesamiento en ms: {}", (System.currentTimeMillis() - start));
        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping
    @ApiOperation(tags = "products", value = "Create new product")
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(
            @Valid @RequestBody ProductRequest request,
            @RequestHeader Map<String, String> headers
    ) throws ExceptionApi {
        long start = System.currentTimeMillis();
        log.info("Headers recibidos: {}", headers);
        log.info("Request recibido: {}", request);
        String idAcceso = sanitizeIdAcceso(headers.get(ConstantHeader.X_ID_ACCESO));
        log.info("IdAcceso sanitizado: {}", idAcceso);
        
        Product product = productMapper.toDomain(request);
        log.info("Product mapeado: {}", product);
        Product savedProduct = productService.createProduct(product);
        log.info("Product guardado: {}", savedProduct);
        ProductResponse response = productMapper.toResponse(savedProduct);
        log.info("Response generado: {}", response);
        
        ApiResponse<ProductResponse> apiResponse = ApiResponse.<ProductResponse>builder()
                .codigo("201." + appConfig.getMicroserviceName() + "." + appConfig.getIdApi() + "201")
                .mensaje("Producto creado exitosamente")
                .folio(utilSession.getRequestFolio())
                .advertencia(Constants.USAGE_WARNING)
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
        
        log.info("Tiempo de procesamiento en ms: {}", (System.currentTimeMillis() - start));
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @PutMapping("/{id}")
    @ApiOperation(tags = "products", value = "Update product")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @PathVariable String id,
            @Valid @RequestBody ProductRequest request,
            @RequestHeader Map<String, String> headers
    ) throws ExceptionApi {
        long start = System.currentTimeMillis();
        String idAcceso = sanitizeIdAcceso(headers.get(ConstantHeader.X_ID_ACCESO));
        log.info("PUT /api/v1/products/{} - IdAcceso: {}", id, idAcceso);
        
        Product product = productMapper.toDomain(id, request);
        Product updatedProduct = productService.updateProduct(id, product);
        ProductResponse response = productMapper.toResponse(updatedProduct);
        
        ApiResponse<ProductResponse> apiResponse = ApiResponse.<ProductResponse>builder()
                .codigo("200." + appConfig.getMicroserviceName() + "." + appConfig.getIdApi() + "200")
                .mensaje("Producto actualizado exitosamente")
                .folio(utilSession.getRequestFolio())
                .advertencia(Constants.USAGE_WARNING)
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
        
        log.info("Tiempo de procesamiento en ms: {}", (System.currentTimeMillis() - start));
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    @ApiOperation(tags = "products", value = "Delete product")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(
            @PathVariable String id,
            @RequestHeader Map<String, String> headers
    ) throws ExceptionApi {
        long start = System.currentTimeMillis();
        String idAcceso = sanitizeIdAcceso(headers.get(ConstantHeader.X_ID_ACCESO));
        log.info("DELETE /api/v1/products/{} - IdAcceso: {}", id, idAcceso);
        
        productService.deleteProduct(id);
        
        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .codigo("200." + appConfig.getMicroserviceName() + "." + appConfig.getIdApi() + "200")
                .mensaje("Producto eliminado exitosamente")
                .folio(utilSession.getRequestFolio())
                .advertencia(Constants.USAGE_WARNING)
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
        
        log.info("Tiempo de procesamiento en ms: {}", (System.currentTimeMillis() - start));
        return ResponseEntity.ok(apiResponse);
    }

    private String sanitizeIdAcceso(String idAcceso) throws ExceptionApi {
        log.info("Sanitizando idAccess: '{}'", idAcceso);
        if (idAcceso == null || idAcceso.isBlank()) {
            log.error("IdAccess no válido. valor recibido: '{}'", idAcceso);
            utilException.throwNoAuthException();
            return null;
        }
        String sanitized = idAcceso.trim();
        log.info("IdAccess sanitizado: '{}'", sanitized);
        return sanitized;
    }
} 