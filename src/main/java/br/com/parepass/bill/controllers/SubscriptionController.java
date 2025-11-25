package br.com.parepass.bill.controllers;

import java.net.URI;

import br.com.parepass.bill.dto.subscriptions.CreateSubscriptionDTO;
import br.com.parepass.bill.services.subscription.ISubscriptionService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/subscription")
public class SubscriptionController {

    @Inject
    private ISubscriptionService subscriptionService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createSubscription(
            @Valid CreateSubscriptionDTO subscription) {
        try {
                this.subscriptionService.createSubscription(subscription);
        return Response.created(
                new URI(
                        "https://parepass.com.br/v1/subscriptions"))
                .build();
        } catch (Exception _) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }

    @DELETE
    public Response deleteSubscription(String subscriptionId) {
        try {
            this.subscriptionService.cancelSubscription(subscriptionId);
            return Response.noContent().build();
        } catch (Exception _) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }
}