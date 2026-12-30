package tn.esprit.autoloc.autolocapi.config;

import java.util.Arrays;
import java.util.Collection;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * Aspect de journalisation appliquant les advices @Before, @After, @AfterReturning et @AfterThrowing
 * sur les méthodes des classes de la couche service.
 */
@Aspect
@Component
@Slf4j
public class LoggingAspect {

  @Pointcut("execution(* tn.esprit.autoloc.autolocapi.service.*.*(..))")
  public void serviceMethods() {
  }

  @Before("serviceMethods()")
  public void logBefore(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    String args = Arrays.toString(joinPoint.getArgs());
    log.info("[AOP @Before] Appel de {}.{}() avec arguments : {}", className, methodName, args);
  }

  @AfterReturning(pointcut = "serviceMethods()", returning = "result")
  public void logAfterReturning(JoinPoint joinPoint, Object result) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    String summary = formatResult(result);
    log.info("[AOP @AfterReturning] Retour normal de {}.{}() -> {}", className, methodName, summary);
  }

  @AfterThrowing(pointcut = "serviceMethods()", throwing = "exception")
  public void logAfterThrowing(JoinPoint joinPoint, Throwable exception) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.error(
        "[AOP @AfterThrowing] Exception dans {}.{}() -> {} : {}",
        className,
        methodName,
        exception.getClass().getSimpleName(),
        exception.getMessage());
  }

  @After("serviceMethods()")
  public void logAfter(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("[AOP @After] Fin d'execution de {}.{}()", className, methodName);
  }

  private String formatResult(Object result) {
    if (result == null) {
      return "void/null";
    }
    if (result instanceof Collection<?> collection) {
      return collection.getClass().getSimpleName() + " (taille=" + collection.size() + ")";
    }
    return result.getClass().getSimpleName();
  }
}
