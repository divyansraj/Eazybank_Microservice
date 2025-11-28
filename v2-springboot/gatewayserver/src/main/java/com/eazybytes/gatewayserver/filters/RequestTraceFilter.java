package com.eazybytes.gatewayserver.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Order(1) // Setting the order of the filter to be executed first
@Component // Registering the filter as a Spring Bean
public class RequestTraceFilter implements GlobalFilter {

    private static final Logger logger = LoggerFactory.getLogger(RequestTraceFilter.class);

    @Autowired
    FilterUtility filterUtility;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders requestHeaders = exchange.getRequest().getHeaders();
        if(isCorrelationIdPresent(requestHeaders)){
            logger.debug("eazyBank-correlation-id found in the request headers: {}. ",
                    filterUtility.getCorrelationId(requestHeaders));
        }else{
            String correlationId = generateCorrelationId();
            exchange= filterUtility.setCorrelationId(exchange, correlationId);
            logger.debug("eazyBank-correlationid generated in RequestTraceFilter: {}. ", correlationId);
        }
        return chain.filter(exchange); // Proceeding to the next filter in the chain
    }

    private String generateCorrelationId() {
        return java.util.UUID.randomUUID().toString();
    }

    private boolean isCorrelationIdPresent(HttpHeaders requestHeaders) {
        if(filterUtility.getCorrelationId(requestHeaders) != null){
            return true;
        }else {
            return false;
        }
    }
}
