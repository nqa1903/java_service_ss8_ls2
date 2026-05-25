package com.rikkeiedu.ss8_ls2.repository;

import com.rikkeiedu.ss8_ls2.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository
        extends JpaRepository<
        ErrorLog,
        Long> {
}