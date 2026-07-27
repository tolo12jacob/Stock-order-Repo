/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockorder.rest;

import com.stockorder.entity.Product;
import com.stockorder.service.ProductService;
import java.util.List;
import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.*;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author Jacob
 */

@Path("/products")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {
    
    @Inject
    private ProductService productService;
    
    //GET /api/products
    // Optional query params: ?category=Electronics  ?keyword=widget
    
    @GET
    public Response getAllProducts(@QueryParam("category") String category, @QueryParam("keyword") String keyword){
        try{
            List<Product> products;
            
            if(keyword != null && !keyword.trim().isEmpty()){
                products = productService.searchByName(keyword);
            }
            else if(category != null && !category.trim().isEmpty()){
                products = productService.getByCategory(category);
            }
            else{
                products = productService.getAllProducts();
            }
            return Response.ok(ApiResponse.ok(products)).build();
        }
        
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
    }
    
    //GET /api/products/{id}
    
    @GET
    @Path("/{id}")
    public Response getProduct(@PathParam("id") Long id){
        try{
            
            Product product = productService.getProductById(id);
            
            if(product == null){
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(ApiResponse.error(404, "Product not found with ID" + id))
                        .build();
            }
            
            return Response.ok(ApiResponse.ok(product)).build();
            
            
        }
        
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
    }
    
    //GET /api/products/low-stock
    @GET
    @Path("/low-stock")
    public Response getLowStockProducts(){
        
        try{
            
            List<Product> products = productService.getLowStockProducts();
            
            return Response.ok(ApiResponse.ok(products)).build();
            
            
            
            
        }
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        
    }
    
    
    //GET /api/products/categories
    @GET
    @Path("/categories")
    public Response getCategories(){
        try{
            
            List<String> categories = productService.getAllCategories();
            
            return Response.ok(ApiResponse.ok(categories)).build();
            
            
            
            
        }
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
    }
    
    //POST /api/products
    @POST
    public Response createProduct(Product product){
        
       
        try{
            Product created = productService.createProduct(product);
            
            return Response.status(Response.Status.CREATED)
                    .entity(ApiResponse.created(created, "Product " + product.getName() + 
                            "has created successfully")).build();
            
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
    
    
    //PUT /api/products/{id}
    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") Long id, Product product){
        
        try{
            
            
            product.setId(id);
            Product updated = productService.updateProduct(product);
            
            return Response.ok(ApiResponse.ok(updated,"Product updated successfully"))
                    .build();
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
    
    
    
    @PATCH
    @Path("/{id}/reorder-level")
    public Response updateReorderLevel(@PathParam("id") Long id, 
            @QueryParam("newLevel") int newLevel){
        
        try{
            
            productService.updateReorderLevel(id, newLevel);
            
            return Response.ok(ApiResponse.ok(null, "Reorder level updated to " + newLevel +".")).build();
            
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
    
    
    //DELETE /api/products/{id}
    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") Long id){
        
        try{
            
            productService.deleteProduct(id);
            
            return Response.ok(ApiResponse.ok(null,"Product with ID, " + id + " has been deleted")).build();
            
        }
        
        catch(IllegalArgumentException il){
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ApiResponse.error(400, il.getMessage())).build();
        }
        
        
        catch(Exception e){
            
            return Response.serverError()
                    .entity(ApiResponse.error(500, e.getMessage())).build();
        }
        //return Response.ok(ApiResponse.ok(null,"Product with ID, " + id + " has been deleted")).build();
            
        
    }
    
}
