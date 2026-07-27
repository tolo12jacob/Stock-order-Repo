/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package com.stockorder.backing;

import com.stockorder.entity.Product;
import com.stockorder.entity.StockMovement;
import com.stockorder.service.ProductService;
import com.stockorder.service.StockService;
import javax.inject.Named;
import javax.faces.view.ViewScoped;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;

/**
 *
 * @author Jacob
 */
@Named(value = "stockBean")
@ViewScoped //views for as long as user is on the page
public class StockBean implements Serializable {

    
    @Inject private StockService stockService;
    @Inject private ProductService productService;
    
    
    private List<Product> products;
    private List<Product> lowStockProducts;
    private List<StockMovement> selectedProductMovements;
    private Map<Long,Integer> stockLevels;
    
    private Product selectedProduct;
    private int addQuantity;
    private String addNotes;
    
    //stock overview
    
    public List<Product> getProducts(){
        
        if(products==null){
            products = productService.getAllProducts();
            System.out.println("[StockBean] Loaded " + products.size() + " products");
        }
        
        
        
        return products;
        
    }
    
    public List<Product> getLowStocks(){
        
        if(lowStockProducts == null){
            lowStockProducts = productService.getLowStockProducts();
        }
        
        return lowStockProducts;
    }
    
    
    public int getStockLevel(Long productId){
        
        return stockService.getCurrentStock(productId);
        
    }
    
    //stock movement history for a product
    
    public void loadMovements(Product product){
        this.selectedProduct = product;
        this.selectedProductMovements = stockService.getMovementsForProducts(product.getId());
    }
    
    public void addStock(){
        if(selectedProduct == null){
            addMessage(FacesMessage.SEVERITY_WARN, "No product", "Please select a product first");
            return;
            
        }
        
        if(addQuantity < 1){
            addMessage(FacesMessage.SEVERITY_WARN, "Invalid quantity", "Please select at least one product");
            return;
        }
        
        try{
            
            stockService.addStock(selectedProduct, addQuantity, addNotes != null ? addNotes : "Manual stock addition");
            refresh();
            
            addMessage(FacesMessage.SEVERITY_INFO, "Stock updated", addQuantity + " units added to " + selectedProduct.getName());
            addQuantity = 0;
            addNotes = null;
            
        }
        
        catch(Exception e){
            addMessage(FacesMessage.SEVERITY_ERROR, "Update failed", e.getMessage());
        }
    }
    
    public void refresh(){
        products = null;
        lowStockProducts = null;
        selectedProductMovements = null;
    }
    
    //helpers
    private void addMessage(FacesMessage.Severity severity,String summary, String detail){
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }
    
    
    
    //public StockBean() {
    //}

    public StockService getStockService() {
        return stockService;
    }

    public ProductService getProductService() {
        return productService;
    }

    public List<Product> getLowStockProducts() {
        return lowStockProducts;
    }

    public List<StockMovement> getSelectedProductMovements() {
        return selectedProductMovements;
    }

    public Map<Long, Integer> getStockLevels() {
        return stockLevels;
    }

    public Product getSelectedProduct() {
        return selectedProduct;
    }

    public int getAddQuantity() {
        return addQuantity;
    }

    public String getAddNotes() {
        return addNotes;
    }

    public void setStockService(StockService stockService) {
        this.stockService = stockService;
    }

    public void setProductService(ProductService productService) {
        this.productService = productService;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void setLowStockProducts(List<Product> lowStockProducts) {
        this.lowStockProducts = lowStockProducts;
    }

    public void setSelectedProductMovements(List<StockMovement> selectedProductMovements) {
        this.selectedProductMovements = selectedProductMovements;
    }

    public void setStockLevels(Map<Long, Integer> stockLevels) {
        this.stockLevels = stockLevels;
    }

    public void setSelectedProduct(Product selectedProduct) {
        this.selectedProduct = selectedProduct;
    }

    public void setAddQuantity(int addQuantity) {
        this.addQuantity = addQuantity;
    }

    public void setAddNotes(String addNotes) {
        this.addNotes = addNotes;
    }
    
    
}
