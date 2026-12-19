package app;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class MyFilter implements GlobalFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("filter calling.....");

        ServerHttpRequest request = exchange.getRequest();
        HttpHeaders headers = request.getHeaders();
        if (!headers.containsHeader("Secret")) {
            throw new RuntimeException("Invalid Request");
        }
        String secret = headers.getFirst("Secret");
        if (!"sps@123".equals(secret)) {
            throw new RuntimeException("Invalid Request");
        }
        return chain.filter(exchange);
    }
}