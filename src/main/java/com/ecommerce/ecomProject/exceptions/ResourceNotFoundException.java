package com.ecommerce.ecomProject.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    Long fieldId;
    String resourceName;
    String fieldName;
    String field;

    public ResourceNotFoundException(String resourceName, String fieldName, String field) {
        super(String.format("%s not found with %s : %s",resourceName,fieldName,field));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.field = field;
    }

    public ResourceNotFoundException(Long fieldId, String field, String resourceName) {
        super(String.format("%s not found with %d : %s",resourceName,fieldId,field));
        this.fieldId = fieldId;
        this.field = field;
        this.resourceName = resourceName;
    }



}
