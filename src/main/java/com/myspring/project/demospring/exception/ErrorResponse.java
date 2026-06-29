package com.myspring.project.demospring.exception;

public record ErrorResponse(int status, String message, long timestamp) {}
