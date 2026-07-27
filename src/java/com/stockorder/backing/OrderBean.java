/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package com.stockorder.backing;

import com.stockorder.entity.Order;
import com.stockorder.entity.Product;
import com.stockorder.service.OrderService;
import com.stockorder.service.StockService;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
//import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;

/**
 *
 * @author Jacob
 */
@Named(value = "orderBean")
@SessionScoped
public class OrderBean implements Serializable {

    @Inject private OrderService orderService;
    
    @Inject private StockService stockService;
    
    //cart holds productId
    
    private Map<Long,Integer> cart = new LinkedHashMap<>();
    private List<Product> cartProducts = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();
    private Order selectedOrder;
    private String customerName;
    private Long selectedProductId;
    private int selectedQuantity = 1;
    
    
    //cart operations
    public void addToCart(){
        if(selectedProductId == null || selectedQuantity < 1){
            addMessage(FacesMessage.SEVERITY_WARN, "Invalid selection", "Please select a product and quantity.");
            
            return;
        }
        
        cart.merge(selectedProductId, selectedQuantity, Integer::sum);
        addMessage(FacesMessage.SEVERITY_INFO, "Added to cart", "Product added successfully");
        
    }
    
    public void removeFromCart(Long productId){
        
        cart.remove(productId);
        addMessage(FacesMessage.SEVERITY_INFO, "Removed from cart", "Item removed successfully");
        
    }
    
    public void clearCart(){
        cart.clear();
        customerName = null;
    }
    
    //order placement
    
    public String placeOrder(){
        
        if(customerName == null ||customerName.trim().isEmpty()){
            addMessage(FacesMessage.SEVERITY_ERROR, "Missing name", "Please enter name.");
            return null; //stay on same page
        }
        
        if(cart.isEmpty()){
            addMessage(FacesMessage.SEVERITY_WARN, "Empty cart", "Please add at least one item.");
            
            return null;
        }
        
        try{
            Order placed = orderService.placeOrder(customerName.trim(), cart);
            clearCart();
            
            addMessage(FacesMessage.SEVERITY_INFO, "Order placed", "Order # " + placed.getId() + " confirmed");
            
            return "orders?faces-redirect=true"; //to order list
            
        }
        
        catch(Exception e){
            //
            addMessage(FacesMessage.SEVERITY_ERROR, "Order failed", e.getMessage());
            return null;
        }
        
    }
    
    
    public List<Order> getOrders(){
        
        if(orders == null){
            
            orders = orderService.getAllOrders();
        }
        return orders;
    }
    
    public void loadOrder(Long id){
        selectedOrder = orderService.getOrderWithItems(id);
    }
    
    public void cancelOrder(Long orderId){
        try{
            
            orderService.cancelOrder(orderId);
            orders = null; //force reload
            
            addMessage(FacesMessage.SEVERITY_INFO, "Cancelled", "Order # " + orderId + " cancelled");
        }
        
        catch(Exception e){
            //
            addMessage(FacesMessage.SEVERITY_ERROR, "Cancel failed", e.getMessage());
            
        }
        
    }
    
    
    public void refreshOrders(){
        orders = null;
    }
    
    
    private void addMessage(FacesMessage.Severity severity,String summary, String detail){
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
        
    }
    
    
    
    
    //public OrderBean() {
    //}

    public OrderService getOrderService() {
        return orderService;
    }

    public StockService getStockService() {
        return stockService;
    }

    public Map<Long, Integer> getCart() {
        return cart;
    }

    public List<Product> getCartProducts() {
        return cartProducts;
    }

    public Order getSelectedOrder() {
        return selectedOrder;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getSelectedProductId() {
        return selectedProductId;
    }

    public int getSelectedQuantity() {
        return selectedQuantity;
    }

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void setStockService(StockService stockService) {
        this.stockService = stockService;
    }

    public void setCart(Map<Long, Integer> cart) {
        this.cart = cart;
    }

    public void setCartProducts(List<Product> cartProducts) {
        this.cartProducts = cartProducts;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void setSelectedOrder(Order selectedOrder) {
        this.selectedOrder = selectedOrder;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setSelectedProductId(Long selectedProductId) {
        this.selectedProductId = selectedProductId;
    }

    public void setSelectedQuantity(int selectedQuantity) {
        this.selectedQuantity = selectedQuantity;
    }
    
    
}
