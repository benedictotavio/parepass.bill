package br.com.parepass.bill.controllers;

import java.util.Map;

import br.com.parepass.bill.services.payment.IPaymentService;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/payment")
public class PaymentControllers {

    @Inject
    private final IPaymentService paymentService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String hello() {
        return Json.createObjectBuilder(
                Map.of("message", "Hello from Quarkus REST")).build().toString();
    }
}