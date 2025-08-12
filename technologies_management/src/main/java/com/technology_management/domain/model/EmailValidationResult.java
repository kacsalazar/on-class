package com.technology_management.domain.model;

public record EmailValidationResult(String deliverability, String quality_score) { }

