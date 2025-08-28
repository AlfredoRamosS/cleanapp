package com.esfe.cleanapp.domain.port.in;


import com.esfe.cleanapp.domain.port.in.CheckDbHealthUseCase;
import com.esfe.cleanapp.domain.port.out.SqlHealthPort;

public interface CheckDbHealthUseCase {
    boolean isHealthy();
}
