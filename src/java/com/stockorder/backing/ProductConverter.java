/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockorder.backing;

import com.stockorder.entity.Product;
import com.stockorder.service.ProductService;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.inject.Inject;

/**
 *
 * @author Jacob
 */
public class ProductConverter implements Converter<Product>{
    
    @Inject
    private ProductService productService;

    @Override
    public Product getAsObject(FacesContext context, UIComponent component, String value) {
        if(value == null || value.isEmpty()) return null;
        
        return productService.getProductById(Long.parseLong(value));
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Product product) {
        
        if(product == null) return "";
        
        return String.valueOf(product.getId());
        
    }
    
}
