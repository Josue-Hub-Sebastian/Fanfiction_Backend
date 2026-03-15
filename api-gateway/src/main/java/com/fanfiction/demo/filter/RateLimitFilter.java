// gateway: filter/RateLimitFilter.java
package com.fanfiction.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RateLimitFilter implements Filter {

    
    private final Map<String, long[]> requests = new ConcurrentHashMap<>();
    
    private static final int MAX_REQUESTS = 30;      
    private static final long WINDOW_MS = 60_000L;   
    //Rutas sensibles con límite más estricto
    private static final int MAX_AUTH_REQUESTS = 5;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        
        String ip = getClientIp(request);
        String path = request.getRequestURI();
        
        int limit = path.contains("/login") || path.contains("/register") 
            ? MAX_AUTH_REQUESTS : MAX_REQUESTS;

        if (isRateLimited(ip + ":" + path, limit)) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("{\"error\": \"Demasiadas solicitudes. Intenta más tarde.\"}");
            return;
        }

        chain.doFilter(req, res);
    }

    private boolean isRateLimited(String key, int limit) {
        long now = System.currentTimeMillis();
        requests.compute(key, (k, v) -> {
            if (v == null || now - v[1] > WINDOW_MS) {
                return new long[]{1, now};
            }
            v[0]++;
            return v;
        });
        return requests.get(key)[0] > limit;
    }

    private String getClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        return (forwarded != null) ? forwarded.split(",")[0].trim() 
                                   : request.getRemoteAddr();
    }
}