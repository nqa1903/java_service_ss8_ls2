package com.rikkeiedu.ss8_ls2.aspect;

import com.rikkeiedu.ss8_ls2.entity.ErrorLog;
import com.rikkeiedu.ss8_ls2.repository.ErrorLogRepository;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class ErrorAspect {

    private final ErrorLogRepository repo;

    public ErrorAspect(
            ErrorLogRepository repo
    ) {
        this.repo = repo;
    }

    @AfterThrowing(
            pointcut =
                    "execution(* com.rikkeiedu.ss8_ls2.service.*.*(..))",

            throwing = "ex"
    )
    public void saveError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        ErrorLog log =
                new ErrorLog();

        log.setTimestamp(
                LocalDateTime.now()
        );

        log.setMethodName(
                joinPoint
                        .getSignature()
                        .getName()
        );

        log.setExceptionMessage(
                ex.getMessage()
        );

        repo.save(log);
    }
}