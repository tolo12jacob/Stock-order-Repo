/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.stockorder.rest;

/**
 *
 * @author Jacob
 */
//public class OrderPdfResource {
    
//}




import com.stockorder.service.OrderPdfService;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.enterprise.context.RequestScoped;

@Path("/orders/{id}/pdf")
@RequestScoped
public class OrderPdfResource {

    @Inject
    private OrderPdfService pdfService;

    @GET
    @Produces("application/pdf")
    public Response downloadPdf(@PathParam("id") Long orderId) {
        try {
            byte[] pdf = pdfService.generateOrderPdf(orderId);
            return Response.ok(pdf)
                .header("Content-Disposition",
                    "attachment; filename=\"order-" + orderId + ".pdf\"")
                .header("Content-Type", "application/pdf")
                .build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity("Order not found: " + orderId)
                .type(MediaType.TEXT_PLAIN)
                .build();
        }
    }
}
