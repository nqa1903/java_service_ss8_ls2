package com.rikkeiedu.ss8_ls2.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class ErrorLog {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )
    private Long id;

    private LocalDateTime timestamp;

    private String methodName;

    private String exceptionMessage;

    public void setTimestamp(
            LocalDateTime timestamp
    ) {
        this.timestamp =
                timestamp;
    }

    public void setMethodName(
            String methodName
    ) {
        this.methodName =
                methodName;
    }

    public void setExceptionMessage(
            String exceptionMessage
    ) {
        this.exceptionMessage =
                exceptionMessage;
    }
}