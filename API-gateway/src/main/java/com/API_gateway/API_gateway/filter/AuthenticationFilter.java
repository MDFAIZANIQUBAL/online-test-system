package com.API_gateway.API_gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;


@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config>
{
	
	public AuthenticationFilter() {
		super(Config.class);
	}

	@Autowired
	RoutingValidator routingValidator;
//	@Autowired
//	RestTemplate restTemplate;
	@Autowired
	private WebClient.Builder webClientBuilder;

	public static class Config {
	}

	@Override
	public GatewayFilter apply(Config config) {
		System.out.println("hello");
		// TODO Auto-generated method stub
		return ((exchange,chain)->{
			ServerHttpRequest request=exchange.getRequest();
			String Path=request.getPath().toString();
			System.out.println(Path);
			if(routingValidator.isSecured.test(request))
			{
				System.out.println(routingValidator.isSecured.test(request) + " TRUE");
				if(!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION))
				{
					System.out.println("No AUTHORIZATION");
					throw new RuntimeException("Missing Authorization....................");
				}
				String authHeader=request.getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
				System.out.println(authHeader);
				if(authHeader!=null && authHeader.startsWith("Bearer "))
				{
					authHeader=authHeader.substring(7);
					System.out.println(" Token" +authHeader);
				}
				try 
				{
					
					
					//ResponseEntity<String> rest=restTemplate.exchange("http://userservice/auth/Validatetoken?Authorization="+authHeader,HttpMethod.GET,null, String.class);
					
					
					return webClientBuilder.build()
			        .get()
			        .uri("http://userservice/auth/Validatetoken")
			        .header("Authorization", "Bearer " + authHeader)
			        .retrieve()
			        .bodyToMono(String.class)
					 .flatMap(role->{
			        	
			        	String path = exchange.getRequest().getPath().toString();
		                if (path.startsWith("/question") && role.equals("ROLE_USER")) {
		                	System.out.println(" Access");
		                    return chain.filter(exchange);
		                } else if (path.startsWith("/assessment")) {
		                    return chain.filter(exchange);
		                } else {
		                    exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
		                    return exchange.getResponse().setComplete();
		                }
			        	
			        })
			        
			        .onErrorResume(e -> Mono.error(new RuntimeException("Unauthorized Access to Application")));
	
					}
			
				catch(Exception e)
				{
					
					throw new RuntimeException("Unauthorized Access to Application" + e.getMessage());
				}
			}
			
			
			return chain.filter(exchange);
		});
	}

	
	
}



//Bearer 6IkFETUlOIiwic3ViIjoicmFtQGdtYWlsLmNvbSIsImlhdCI6MTc1Mzc3MDU3MywiZXhwIjoxNzUzNzcxNDczfQ.tK3AR5ewERJLCx0ItPAlfxsw-xhAnN1y8XBPsqBu-GA