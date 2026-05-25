package main.bai5;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {
    @AfterThrowing(
            pointcut = "execution(* com.example.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void monitorSystemFailure(Exception ex) {
        try {
            String requestId = UUID.randomUUID().toString();
            MDC.put("requestId", requestId);
            log.error(
                    "System failure detected. requestId={}, error={}",
                    requestId,
                    ex.getMessage(),
                    ex
            );

        } finally {
            MDC.clear();
        }
    }
}