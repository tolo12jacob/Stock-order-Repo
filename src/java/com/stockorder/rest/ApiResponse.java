/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockorder.rest;

/**
 *
 * @author Jacob
 * @param <T>
 */
public class ApiResponse<T> {
    
    private boolean success;
    private String message;
    private T data;
    private int statusCode;
    
    private ApiResponse(){}
    
    public static <T> ApiResponse<T> ok(T data){
        
        ApiResponse<T> r = new ApiResponse<>();
        
        r.success = true;
        r.data = data;
        r.statusCode = 200;
        
        return r;
    }
    
    public static <T> ApiResponse<T> ok(T data, String message){
        
        ApiResponse<T> r = ok(data);
        r.message = message;
        return r;
        
    }
    
    
    public static <T> ApiResponse<T> created(T data, String message){
        ApiResponse<T> r = new ApiResponse<>();
            
        r.success = true;
        r.data = data;
        r.message = message;
        r.statusCode = 201;
            
        return r;
            
    }
    
    
    public static <T> ApiResponse<T> error(int statusCode, String message){
        ApiResponse<T> r = new ApiResponse<>();
        
        r.success = false;
        r.message = message;
        r.statusCode = statusCode;
        
        return r;
        
    }    

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }

    public int getStatusCode() {
        return statusCode;
    }
        
    
    

    
    
}
