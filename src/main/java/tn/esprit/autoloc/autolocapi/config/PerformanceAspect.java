package tn.esprit.autoloc.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Aspect de mesure de performance appliquant @Around sur les méthodes des classes de la couche service.
 */
@Aspect
@Component
@Slf4j
public class PerformanceAspect {

  @Around("execution(* tn.esprit.autoloc.autolocapi.service.*.*(..))")
  public Object measureExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
    String className = proceedingJoinPoint.getTarget().getClass().getSimpleName();
    String methodName = proceedingJoinPoint.getSignature().getName();

    long startTime = System.currentTimeMillis();
    log.info("[AOP @Around] Debut chronometrage de {}.{}()", className, methodName);

    try {
      return proceedingJoinPoint.proceed();
    } finally {
      long elapsedTime = System.currentTimeMillis() - startTime;
      log.info("[AOP @Around] Temps d'execution de {}.{}() : {} ms", className, methodName, elapsedTime);
    }
  }
}
