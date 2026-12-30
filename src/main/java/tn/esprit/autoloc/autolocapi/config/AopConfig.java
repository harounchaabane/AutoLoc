package tn.esprit.autoloc.autolocapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Configuration Spring AOP activant les proxies AspectJ pour les aspects de journalisation et de performance.
 */
@Configuration
@EnableAspectJAutoProxy
public class AopConfig {
}
