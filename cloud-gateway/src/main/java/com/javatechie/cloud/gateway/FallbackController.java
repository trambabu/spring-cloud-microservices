package com.javatechie.cloud.gateway;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

	@RequestMapping("/orderFallBack")
	public Mono<String> orderServiceFallback(){
		System.out.println("<<<<<<<<<<<<<<<<FallbackController>>>>>>>>>>>>>");
		System.out.println("Order service taking too long to respond or down, please try later");

		return Mono.just("Order service taking too long to respond or down, please try later");
		
	}
	@RequestMapping("/productFallBack")
	public Mono<String> paymentServiceFallback(){
		return Mono.just("Payment service taking too long to respond or down, please try later");
		
	}
}
