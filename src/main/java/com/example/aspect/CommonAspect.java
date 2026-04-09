package com.example.aspect;

import com.example.security.AuthService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * Concern	Implemented in
 * Logging	@Before for all service methods
 * Performance	@Around advice
 * Security	@Before on placeOrder()
 * Transaction	@Before + @AfterReturning on processPayment()
 * Retry	@Around on cancelOrder()
 */
@Aspect
@Component
public class CommonAspect {

    private final AuthService authService;

    public CommonAspect(AuthService authService) {
        this.authService = authService;
    }

    // 1. Logging
    @Before("execution(* com.example.aopdemo.service.*.*(..))")
    public void logMethodEntry() {
        System.out.println("[LOG] Method called...");
    }

    // 2. Performance Monitoring

    /**
     * Checking method performance
     * @param joinPoint
     * @return
     * @throws Throwable
     */
    @Around("execution(* com.example.aopdemo.service.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed(); // call the actual method
        long end = System.currentTimeMillis();
        System.out.println("[PERF] Time taken: " + (end - start) + "ms");
        return result;
    }

    // 3. Security Check
    @Before("execution(* com.example.aopdemo.service.OrderService.placeOrder(..))")
    public void checkSecurity() {
        System.out.println("[SECURITY] Checking user access...");
        if (!authService.isUserAuthorized()) {
            throw new SecurityException("User not authorized!");
        }
    }

    // 4. Transaction Management (mock)
    @Before("execution(* com.example.aopdemo.service.OrderService.processPayment(..))")
    public void beginTransaction() {
        System.out.println("[TX] Starting transaction...");
    }

    @AfterReturning("execution(* com.example.aopdemo.service.OrderService.processPayment(..))")
    public void commitTransaction() {
        System.out.println("[TX] Committing transaction...");
    }

    // 5. Retry on Exception
    @Around("execution(* com.example.aopdemo.service.OrderService.cancelOrder(..))")
    public Object retryOnFailure(ProceedingJoinPoint joinPoint) throws Throwable {
        int attempts = 0;
        int maxAttempts = 3;
        while (true) {
            try {
                return joinPoint.proceed();//calls actual method which we are intercepting.
            } catch (Exception e) {
                attempts++;
                System.out.println("[RETRY] Attempt " + attempts + " failed: " + e.getMessage());
                if (attempts >= maxAttempts) {
                    throw e;
                }
            }
        }
    }
}
