package com.elektra.marketplace.infrastructure.common;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class UtilSession {

    public String getRequestFolio() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            String folio = (String) attributes.getAttribute("folio", RequestAttributes.SCOPE_REQUEST);
            if (folio == null) {
                folio = UUID.randomUUID().toString();
                attributes.setAttribute("folio", folio, RequestAttributes.SCOPE_REQUEST);
            }
            return folio;
        }
        return UUID.randomUUID().toString();
    }
} 