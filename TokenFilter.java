package com.hms.gateway.filter;


import io.jsonwebtoken.*;
import io.jsonwebtoken.Jwts;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

@Component
public class TokenFilter extends AbstractGatewayFilterFactory<TokenFilter.Config> {
    public TokenFilter() {
        super(Config.class);
    }

    private static final String SECRET_KEY = "u4W8vbdO3qT1LJ1r7fZx1m2Q9yS5vBtC8jE6pY0hR3uF9kP2dA7cV4sN1wG8tZQH3mY6rB0kJ5sP2eX7fV9dQ4lM1jU8oR3s==";

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
                String path= exchange.getRequest().getPath().toString();
                if(path.equals("/user/login") || path.equals("/user/register") /*|| path.equals("/user/test")*/){
                    return chain.filter(exchange.mutate().request(req->req.header("X-Secret-Key","SECRET")).build());
                }
                HttpHeaders header = exchange.getRequest().getHeaders();
                if(!header.containsKey(HttpHeaders.AUTHORIZATION)){
                    throw new RuntimeException("Authentication header is missing");
                }
                String authHeader = header.getFirst(HttpHeaders.AUTHORIZATION);
                if(authHeader==null || !authHeader.startsWith("Bearer")){
                    throw new RuntimeException("Authentication header is invalid");
                }
                String token = authHeader.substring(7);
                try {
                   /* Claims claims= Jwts.parserBuilder()
                            .setSigningKey(SECRET_KEY).build()
                            .parseClaimsJws(token).getBody();*/

                    final Jws<Claims> jws = Jwts.parserBuilder()
                            .setSigningKey(SECRET_KEY)
                            .build()
                            .parseClaimsJws(token);

                    exchange = exchange.mutate().request(req-> req.header("X-Secret-Key","SECRET")).build();
                }
                catch (Exception e){

                    throw new RuntimeException("Token is invalid "+ e.getMessage());
                }
                return chain.filter(exchange);
        };

    }

    public static class Config {

    }
}
