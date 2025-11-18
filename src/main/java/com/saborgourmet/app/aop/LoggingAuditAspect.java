package com.saborgourmet.app.aop;

import com.saborgourmet.app.entities.Bitacora;
import com.saborgourmet.app.repositories.BitacoraRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAuditAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAuditAspect.class);

    @Autowired
    private BitacoraRepository bitacoraRepository;
    @Pointcut("execution(* com.saborgourmet.app.controllers.UsuarioController.*(..))")
    public void usuarioControllerMethods() {
    }

    @AfterReturning(pointcut = "usuarioControllerMethods()")
    public void logAction(JoinPoint joinPoint) {

        String username = "SISTEMA";
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            username = authentication.getName();
        }

        String action = joinPoint.getSignature().getName();

        Bitacora bitacora = new Bitacora();
        bitacora.setNombreUsuario(username);
        bitacora.setAccion(action);
        bitacora.setFechaHora(LocalDateTime.now());

        bitacoraRepository.save(bitacora);

        log.info("--- AUDITORÍA (AOP) ---: Usuario '{}' ejecutó la acción '{}'", username, action);
    }
}