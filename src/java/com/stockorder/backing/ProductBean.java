/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package com.stockorder.backing;

import com.stockorder.entity.Product;
import com.stockorder.service.ProductService;
import javax.inject.Named;
import javax.faces.view.ViewScoped;
import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;

/**
 *
 * @author Jacob
 */
@Named(value = "productBean")
@ViewScoped
public class ProductBean implements Serializable {

    @Inject private ProductService productService;
    
    
    private List<Product> products;
    private List<String> categories;
    private Product selectedProduct = new Product();
    private String searchKeyWord;
    private String selectedCategory;;
    
    public List<Product> getProducts(){
        
        if(products == null){
            products = productService.getAllProducts();
        }
        
        return products;
    }
    
    public List<String> getCategories(){
        if(categories == null){
            
            categories = productService.getAllCategories();
        }
        
        return categories;
    }
    
    public void search(){
        
        if(searchKeyWord != null && !searchKeyWord.trim().isEmpty()){
            products = productService.searchByName(searchKeyWord.trim());
        }
        
        else{
            productService.getAllProducts();
        }
    }
    
    public void filterByCategory(){
        if(selectedCategory != null && !selectedCategory.trim().isEmpty()){
            products = productService.getByCategory(selectedCategory);
        }
        
        else{
            productService.getAllProducts();
        }
        
    }
    
    //save products
    
    public String saveProducts(){
        
        try{
            
            if(selectedProduct.getId() == null){
                productService.createProduct(selectedProduct);
                addMessage(FacesMessage.SEVERITY_INFO, "Created", selectedProduct.getName() + " has been added");
            }
            else{
                productService.updateProduct(selectedProduct);
                addMessage(FacesMessage.SEVERITY_INFO, "Updated", selectedProduct.getName() + " has been updated");
            }
            
            selectedProduct = new Product(); //reset
            products = null; //forces list reload
            
            return "products?faces-redirect=true";
           
            
        }
        catch(Exception e){
            addMessage(FacesMessage.SEVERITY_ERROR, "Save failed", e.getMessage());
            
            return null;
        }
        
        
    }
    
    public void prepareEdit(Product product){
        
        this.selectedProduct = product;
    }
    
    public void prepareNew(){
        this.selectedProduct = new Product();
    }
    
    public void deleteProduct(Long id){
        try{
            productService.deleteProduct(id);
            
            products = null;
            addMessage(FacesMessage.SEVERITY_INFO, "Deleted",  "Product has been removed");
        }
        
        catch(Exception e){
            addMessage(FacesMessage.SEVERITY_ERROR, "Deletion failed", e.getMessage());
            
            
        }
        
    }
    
    private void addMessage(FacesMessage.Severity severity,String summary, String detail){
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }

    public void setProductService(ProductService productService) {
        this.productService = productService;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public void setSelectedProduct(Product selectedProduct) {
        this.selectedProduct = selectedProduct;
    }

    public void setSearchKeyWord(String searchKeyWord) {
        this.searchKeyWord = searchKeyWord;
    }

    public void setSelectedCategory(String selectedCategory) {
        this.selectedCategory = selectedCategory;
    }

    public ProductService getProductService() {
        return productService;
    }

    public Product getSelectedProduct() {
        return selectedProduct;
    }

    public String getSearchKeyWord() {
        return searchKeyWord;
    }

    public String getSelectedCategory() {
        return selectedCategory;
    }
    
    
    
    
    
    
}
