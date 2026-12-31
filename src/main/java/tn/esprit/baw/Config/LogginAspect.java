package tn.esprit.baw.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LogginAspect {


    @AfterReturning(pointcut = "execution(* tn.esprit.baw.Service.ProjetServiceImpl.create(..))")
    public void logginMethod(JoinPoint joinPoint) {
        log.info("method executed"+joinPoint.getSignature().getName());
        log.info("method params:"+joinPoint.getArgs()[0].toString());
    }

    @Around("execution (* tn.esprit.baw.Service.*.*(..))")
    public Object ExecutionTime(ProceedingJoinPoint joinPoint )throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed(); // runs the real method
        } finally {
            System.out.println(joinPoint.getSignature() + " took "
                    + (System.currentTimeMillis() - start) + " ms");
        }


    }

}
