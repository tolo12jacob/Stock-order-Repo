/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockorder.rest;

import com.stockorder.entity.Order;
import com.stockorder.service.OrderService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.PATCH;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author Jacob
 */


@Path("/orders")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {
    
    
    @Inject
    OrderService orderService;
    
    //GET /api/orders
    // Optional query params: ?status=PENDING  ?customer=Jane
    public Response getAllProducts(@QueryParam("status") String status, @QueryParam("customer") String customer){
        
        
        try{
            
            List<Order> orders = orderService.getAllOrders();
            
            if(status != null && !status.trim().isEmpty()){
                orders = orderService.getOrdersByStatus(Order.Status.valueOf(status.toUpperCase()));
            }
            
            else if( customer != null && !customer.trim().isEmpty()){
                orders = orderService.getOrdersByCustomerName(customer);
                
            }
            
            else{
                orders = orderService.getAllOrders();
            }
            return Response.ok(ApiResponse.ok(orders)).build();
            
        }
        catch(IllegalArgumentException il){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ApiResponse.error(400, "Invalid status value. Use PENDING, SHIPPED, CONFIRMED, CANCELLED")).build();
        }
         catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
        
    }
    
    //GET /api/orders/{id}
    @GET
    @Path("/{id}")
    public Response getOrder(@PathParam("id") Long id){
        
        try{
            
            Order order = orderService.getOrder(id);
            
            if(order == null){
                return Response.status(Response.Status.NOT_FOUND).entity(ApiResponse.error(404, "Order not found with ID, " + id)).build();
            }
            return Response.ok(ApiResponse.ok(order)).build();
        }
        
        
        
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
        
    }
    
    
    //POST /api/orders
    //Request body: { "customerName": "Jane", "items": { "1": 2, "3": 5 } 
    @POST
    public Response placeOrder(OrderRequest request){
        try {
            
            if(request == null || request.getCustomerName() == null 
                    || request.getItems() == null || request.getItems().isEmpty()){
                
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity(ApiResponse.error(404, "Customer name and at least one item required")).build();
            }
            
            Order placed = orderService.placeOrder(request.getCustomerName(), request.getItems());
            
            return Response.status(Response.Status.CREATED)
                    .entity(ApiResponse.created(placed, "Order# " + placed.getId() + " placed successfully ")).build();
            
        }
        
        catch(IllegalArgumentException il){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ApiResponse.error(400, il.getMessage())).build();
        }
         catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
    }
    
    
    
    //PATCH /api/orders/{id}/cancel
    @PATCH
    @Path("/{id}/cancel")
    public Response cancelOrder(@PathParam("id") Long id){
        
        try{
            orderService.cancelOrder(id);
            
            return Response.ok(ApiResponse.ok(null, "Order#" + id + " has been cancelled.")).build();
        }
        
        catch(IllegalArgumentException il){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ApiResponse.error(400, il.getMessage())).build();
        }
         catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
    }
    
    //GET /api/orders/count
    @Path("/count")
    public Response getOrders(){
        
        try{
            Map<String,Long> counts = new HashMap<>();
            counts.put("PENDING", orderService.countByStatus(Order.Status.PENDING));
            counts.put("CONFIRMED", orderService.countByStatus(Order.Status.CONFIRMED));
            counts.put("CANCELLED", orderService.countByStatus(Order.Status.CANCELLED));
            counts.put("SHIPPED", orderService.countByStatus(Order.Status.SHIPPED));
            
            return Response.ok(ApiResponse.ok(counts)).build();
            
        }
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
        
        
    }
    
    //Inner request DTO
    //Keeps the REST layer decoupled from the entity directly
    
    public static class OrderRequest{
        
        private String customerName;
        Map<Long,Integer> items;

        public String getCustomerName() {
            return customerName;
        }

        public Map<Long, Integer> getItems() {
            return items;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public void setItems(Map<Long, Integer> items) {
            this.items = items;
        }
        
        
        
    }
}

