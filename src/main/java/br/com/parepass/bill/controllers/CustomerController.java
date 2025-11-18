package br.com.parepass.bill.controllers;

import java.net.URI;

import br.com.parepass.bill.dto.customer.CreateCustomerRequestDTO;
import br.com.parepass.bill.services.customer.ICustomerService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/customer")
public class CustomerController {

    @Inject
    private ICustomerService customerService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createCustomer(@Valid CreateCustomerRequestDTO request) {
        try {
            this.customerService.createCustomer(request);
            return Response.created(
                    URI.create(
                            "https://parepass.com.br/v1/customers"))
                    .build();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getCustomers(){
        var customers = this.customerService.getCustomers();
        return Response.ok(customers).build();
    }
}
