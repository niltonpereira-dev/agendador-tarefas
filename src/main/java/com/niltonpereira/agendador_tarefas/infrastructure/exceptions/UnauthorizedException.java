package com.niltonpereira.agendador_tarefas.infrastructure.exceptions;


import javax.naming.AuthenticationException;

public class UnauthorizedException extends AuthenticationException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
