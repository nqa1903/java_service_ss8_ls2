package com.rikkeiedu.ss8_ls2.aspect;

import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SanitizeAspect {

    @Around("""
execution(
* com.rikkeiedu.ss8_ls2.service
.TicketService.bookTicket(..)
)
""")
    public Object sanitize(
            ProceedingJoinPoint
                    joinPoint
    )
            throws Throwable {

        Object[] args =
                joinPoint.getArgs();

        String name =
                (String) args[1];

        name =
                name.trim()
                        .toUpperCase();

        args[1] = name;

        return joinPoint
                .proceed(args);
    }
}