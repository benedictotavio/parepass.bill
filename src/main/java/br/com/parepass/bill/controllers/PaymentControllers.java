package br.com.parepass.bill.controllers;

import java.util.Map;

import br.com.parepass.bill.services.IPaymentService;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/payment")
public class PaymentControllers {

    private final IPaymentService paymentService;

    @Inject
    public PaymentControllers(IPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String hello() {
        paymentService.generatePixQrCode("123");
        return Json.createObjectBuilder(
                Map.of("message", "Hello from Quarkus REST")).build().toString();
    }
}