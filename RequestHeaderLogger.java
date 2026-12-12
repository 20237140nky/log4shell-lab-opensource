package com.shareadda.api.ShareAdda;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * 모든 HTTP 요청의 주요 헤더를 Log4j 로 기록하는 필터.
 *
 * @Order(HIGHEST_PRECEDENCE) → Spring Security 필터보다 먼저 실행.
 * @Component → 컴포넌트 스캔으로 자동 등록.
 *
 * Log4Shell 취약점이 있는 Log4j 버전에서는 헤더 값에
 * ${jndi:ldap://...} 가 포함되면 JNDI lookup 이 발화한다.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestHeaderLogger implements Filter {

    private static final Logger logger =
            LoggerFactory.getLogger(RequestHeaderLogger.class);

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) servletRequest;

        String ua       = req.getHeader("User-Agent");
        String apiVer   = req.getHeader("X-Api-Version");
        String fwdFor   = req.getHeader("X-Forwarded-For");
        String referer  = req.getHeader("Referer");

        if (ua != null)      logger.info("Header User-Agent: " + ua);
        if (apiVer != null)  logger.info("Header X-Api-Version: " + apiVer);
        if (fwdFor != null)  logger.info("Header X-Forwarded-For: " + fwdFor);
        if (referer != null) logger.info("Header Referer: " + referer);

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
