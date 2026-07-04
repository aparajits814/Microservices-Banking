package com.banking.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Mono;

@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}

	@Bean
	public RouteLocator bankingRoutes(RouteLocatorBuilder routeLocatorBuilder){
		return routeLocatorBuilder.routes()
				.route( p -> (
						p.path("/banking/accounts/**")
								.filters(f -> f.rewritePath("/banking/accounts/(?<segment>.*)","/${segment}")
										.requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
												.setKeyResolver(keyResolver())))
						).uri("lb://ACCOUNTS"))
				.route( p -> (
						p.path("/banking/loans/**")
								.filters(f -> f.rewritePath("/banking/loans/(?<segment>.*)","/${segment}")
										.requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
												.setKeyResolver(keyResolver())))
				).uri("lb://LOANS"))
				.route( p -> (
						p.path("/banking/cards/**")
								.filters(f -> f.rewritePath("/banking/cards/(?<segment>.*)","/${segment}")
										.requestRateLimiter(config -> config.setRateLimiter(redisRateLimiter())
												.setKeyResolver(keyResolver())))
				).uri("lb://CARDS"))
				.build();
	}


	@Bean
	public RedisRateLimiter redisRateLimiter(){
		return new RedisRateLimiter(1,1,1);
	}

	@Bean
	public KeyResolver keyResolver(){
		return exchange -> Mono.justOrEmpty(exchange.getRequest().getHeaders().getFirst("USER"))
				.defaultIfEmpty("ANONYMOUS");
	}

}
